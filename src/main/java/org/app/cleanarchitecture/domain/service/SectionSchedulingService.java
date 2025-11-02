package org.app.cleanarchitecture.domain.service;

import org.app.cleanarchitecture.domain.exception.DomainException;
import org.app.cleanarchitecture.domain.model.Section;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.SectionCode;
import org.app.cleanarchitecture.domain.model.valueobjects.SectionID;
import org.app.cleanarchitecture.domain.model.valueobjects.TeacherID;
import org.app.cleanarchitecture.domain.repository.CourseRepository;
import org.app.cleanarchitecture.domain.repository.EnrollmentRepository;
import org.app.cleanarchitecture.domain.repository.SectionRepository;
import org.app.cleanarchitecture.domain.repository.TeacherRepository;

import java.util.Objects;

public class SectionSchedulingService {

  private final SectionRepository sectionRepo;
  private final EnrollmentRepository enrollmentRepo;
  private final CourseRepository courseRepo;
  private final TeacherRepository teacherRepo;

  public SectionSchedulingService(
      SectionRepository sectionRepo,
      EnrollmentRepository enrollmentRepo,
      CourseRepository courseRepo,
      TeacherRepository teacherRepo
  ) {
    this.sectionRepo = Objects.requireNonNull(sectionRepo);
    this.enrollmentRepo = Objects.requireNonNull(enrollmentRepo);
    this.courseRepo = Objects.requireNonNull(courseRepo);
    this.teacherRepo = Objects.requireNonNull(teacherRepo);
  }

  /** Crear sección garantizando unicidad (course, code, academicPeriod) y profesor válido. */
  public SectionID createSection(SectionID id, CourseID courseId, TeacherID teacherId,
                                 SectionCode code, int capacity, String academicPeriod) {

    courseRepo.mustExist(courseId);
    teacherRepo.mustExist(teacherId);

    boolean unique = sectionRepo.isUniquePerCourseAndPeriod(courseId, code, academicPeriod);
    if (!unique) throw new DomainException("Duplicate section code for course/period.");

    Section s = Section.create(id, courseId, teacherId, code, capacity);
    sectionRepo.save(s);
    sectionRepo.linkAcademicPeriod(id, academicPeriod); // persist el periodo (si lo modelas fuera)
    return id;
  }

  /** Cambiar profesor con regla de carga. */
  public void reassignTeacher(SectionID sectionId, TeacherID newTeacherId, String period) {

    Section section = sectionRepo.findBySectionId(sectionId);

    teacherRepo.mustExist(newTeacherId);

    section.assignTeacher(newTeacherId);

    sectionRepo.save(section);
  }

  /** Redimensionar capacidad respetando matriculados actuales (no reduce por debajo de los inscritos). */
  public void resizeCapacity(SectionID sectionId, int newCapacity) {
    Section s = sectionRepo.findBySectionId(sectionId);
    int enrolled = enrollmentRepo.countBySection(sectionId); // matriculados actuales
    s.resizeCapacity(newCapacity, enrolled);
    sectionRepo.save(s);
  }

  /** Cambiar código garantizando unicidad por periodo. */
  public void changeCode(SectionID sectionId, SectionCode newCode, String academicPeriod) {
    Section s = sectionRepo.findBySectionId(sectionId);
    boolean unique = sectionRepo.isUniquePerCourseAndPeriod(s.courseId(), newCode, academicPeriod);
    if (!unique) throw new DomainException("Duplicate section code for course/period.");
    s.changeCode(newCode);
    sectionRepo.save(s);
  }

  public void deactivate(SectionID sectionId) {
    Section s = sectionRepo.findBySectionId(sectionId);
    s.deactivate();
    sectionRepo.save(s);
  }

  public void activate(SectionID sectionId) {
    Section s = sectionRepo.findBySectionId(sectionId);
    s.activate();
    sectionRepo.save(s);
  }
}

