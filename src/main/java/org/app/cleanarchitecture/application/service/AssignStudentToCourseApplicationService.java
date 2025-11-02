package org.app.cleanarchitecture.application.service;

import org.app.cleanarchitecture.application.dto.command.AssignStudentToCourseCommand;
import org.app.cleanarchitecture.application.dto.command.UnassignStudentToCourseCommand;
import org.app.cleanarchitecture.application.port.in.AssignStudentToCourseUseCase;
import org.app.cleanarchitecture.application.port.in.UnassignStudentToCourseUseCase;
import org.app.cleanarchitecture.domain.exception.NotFoundException;
import org.app.cleanarchitecture.domain.model.Course;
import org.app.cleanarchitecture.domain.model.Student;
import org.app.cleanarchitecture.domain.model.StudentCourse;
import org.app.cleanarchitecture.domain.repository.CourseRepository;
import org.app.cleanarchitecture.domain.repository.StudentCourseRepository;
import org.app.cleanarchitecture.domain.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

/**
 * @author Alonso
 */
@Service
public class AssignStudentToCourseApplicationService implements UnassignStudentToCourseUseCase, AssignStudentToCourseUseCase {

  private final Clock clock;
  private final StudentCourseRepository studentCourseRepository;
  private final StudentRepository studentRepository;
  private final CourseRepository courseRepository;

  public AssignStudentToCourseApplicationService(Clock clock, StudentCourseRepository studentCourseRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
    this.clock = clock;
    this.studentCourseRepository = studentCourseRepository;
    this.studentRepository = studentRepository;
    this.courseRepository = courseRepository;
  }

  @Override
  public void assignStudentToCourse(AssignStudentToCourseCommand assignStudentToCourseCommand) {
    Integer studentId = assignStudentToCourseCommand.getStudentId();
    Integer courseId = assignStudentToCourseCommand.getCourseId();

    Student student = studentRepository.findById(studentId).
        orElseThrow(() -> NotFoundException.ofStudent(studentId));

    Course course = courseRepository.findById(courseId).
        orElseThrow(() -> NotFoundException.ofCourse(courseId));

    Instant now = Instant.now(clock);

    StudentCourse studentCourse = StudentCourse.assign(
      student.getId(), course.getId(), now);

    studentCourseRepository.save(studentCourse);

  }

  @Override
  public void unassignStudentFromCourse(UnassignStudentToCourseCommand unassignStudentToCourseCommand) {

    Integer studentId = unassignStudentToCourseCommand.getStudentId();

    Integer courseId = unassignStudentToCourseCommand.getCourseId();

    Student student = studentRepository.findById(studentId).
        orElseThrow(() -> NotFoundException.ofStudent(studentId));

    Course course = courseRepository.findById(courseId).
        orElseThrow(() -> NotFoundException.ofCourse(courseId));

    Instant now = Instant.now(clock);

    StudentCourse studentCourse = studentCourseRepository.
        findByStudentIdAndCourseId(student.getId().getValue(), course.getId().getValue());

    studentCourse.unassign(now);

    studentCourseRepository.save(studentCourse);

  }
}
