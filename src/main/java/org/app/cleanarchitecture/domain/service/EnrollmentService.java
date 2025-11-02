package org.app.cleanarchitecture.domain.service;

import org.app.cleanarchitecture.domain.exception.DomainException;
import org.app.cleanarchitecture.domain.model.Enrollment;
import org.app.cleanarchitecture.domain.model.Grade;
import org.app.cleanarchitecture.domain.model.Section;
import org.app.cleanarchitecture.domain.model.Student;
import org.app.cleanarchitecture.domain.model.valueobjects.*;
import org.app.cleanarchitecture.domain.repository.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

public class EnrollmentService {

  private final StudentRepository studentRepo;
  private final SectionRepository sectionRepo;
  private final EnrollmentRepository enrollmentRepo;
  private final PrerequisiteRepository prereqRepo;
  private final GradeRepository gradeRepo;

  // Política simple para nota aprobatoria (podrías inyectar otra)
  private final Score passingThreshold;

  public EnrollmentService(
      StudentRepository studentRepo,
      SectionRepository sectionRepo,
      EnrollmentRepository enrollmentRepo,
      PrerequisiteRepository prereqRepo,
      GradeRepository gradeRepo,
      Score passingThreshold
  ) {
    this.studentRepo = Objects.requireNonNull(studentRepo);
    this.sectionRepo = Objects.requireNonNull(sectionRepo);
    this.enrollmentRepo = Objects.requireNonNull(enrollmentRepo);
    this.prereqRepo = Objects.requireNonNull(prereqRepo);
    this.gradeRepo = Objects.requireNonNull(gradeRepo);
    this.passingThreshold = Objects.requireNonNull(passingThreshold);
  }


  /** Regla: sección activa, cupo disponible, no inscrito ya al mismo course/period, prerequisitos aprobados. */
  public EnrollmentID enroll(StudentID studentId, SectionID sectionId, BigDecimal cost) {
    Student student = studentRepo.mustGet(studentId);
    Section section = sectionRepo.findBySectionId(sectionId);

    if (!section.isActive()) throw new DomainException("Section inactive.");

    int currentlyEnrolled = enrollmentRepo.countBySection(sectionId);
    if (!section.canAccept(1, currentlyEnrolled)) {
      throw new DomainException("Section is full.");
    }

    // Unicidad por periodo (course + academic period)
    CourseID courseId = section.courseId();
    String period = sectionRepo.getAcademicPeriod(sectionId);
    boolean already = enrollmentRepo.existsByStudentAndCourseAndPeriod(studentId, courseId, period);
    if (already) throw new DomainException("Student already enrolled for this course in this period.");

    // Prerrequisitos aprobados (passed=true)
    List<CourseID> requiredCourses = prereqRepo.findRequiredCourseIds(courseId);
    if (!requiredCourses.isEmpty()) {
      boolean ok = gradeRepo.hasApprovedAll(studentId, requiredCourses, passingThreshold);
      if (!ok) throw new DomainException("Unmet prerequisites.");
    }

    // Crear matrícula
    EnrollmentID newId = enrollmentRepo.nextId();
    Enrollment e = Enrollment.enroll(newId, student.getId(), section.id(), cost);
    enrollmentRepo.save(e);

    // (opcional) actualizar capacidad si manejas contadores
    return newId;
  }

  /** Registrar pago incremental; si queda >= costo, pasa a PAID. */
  public void registerPayment(EnrollmentID enrollmentId, BigDecimal amount, String reference) {
    Enrollment e = enrollmentRepo.mustGet(enrollmentId);
    e.registerPayment(amount, reference);
    enrollmentRepo.save(e);
  }

  /** Definir o actualizar calificación (respetando ventana de 10 días y reglas de Grade). */
//  public void upsertGrade(EnrollmentID enrollmentId, GradeID gradeId, Score score, String observation) {
//    Enrollment e = enrollmentRepo.mustGet(enrollmentId);
//    // crea si no hay
//    if (e.grade() == null) {
//      Grade g = Grade.create(gradeId, enrollmentId);
//      g.setOrUpdateScore(score, observation, passingThreshold);
//      gradeRepo.save(g);
//      e.upsertGrade(score.value(), observation); // si mantienes evento/consistencia interna
//    } else {
//      Grade g = gradeRepo.mustGet(gradeId);
//      g.setOrUpdateScore(score, observation, passingThreshold);
//      gradeRepo.save(g);
//    }
//    enrollmentRepo.save(e);
//  }

  /** Finalizar calificación (bloquea edición). */
  public void finalizeGrade(EnrollmentID enrollmentId, GradeID gradeId) {
    Enrollment e = enrollmentRepo.mustGet(enrollmentId);
    Grade g = gradeRepo.mustGet(gradeId);
    g.finalizeGrade();
    gradeRepo.save(g);
    enrollmentRepo.save(e);
  }

  /** Completar matrícula: solo si PAID. */
  public void complete(EnrollmentID enrollmentId) {
    Enrollment e = enrollmentRepo.mustGet(enrollmentId);
    e.complete();
    enrollmentRepo.save(e);
  }

  /** Cancelar matrícula (no si COMPLETED). */
  public void cancel(EnrollmentID enrollmentId, String reason) {
    Enrollment e = enrollmentRepo.mustGet(enrollmentId);
    e.cancel(reason);
    enrollmentRepo.save(e);
  }

}
