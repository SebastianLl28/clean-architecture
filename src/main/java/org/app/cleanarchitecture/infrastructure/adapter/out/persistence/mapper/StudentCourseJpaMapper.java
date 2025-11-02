package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.mapper;

import org.app.cleanarchitecture.domain.model.StudentCourse;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.StudentCourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.StudentID;
import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.StudentCourseJpaEntity;
import org.springframework.stereotype.Component;

import java.time.Clock;

/**
 * @author Alonso
 */
@Component
public class StudentCourseJpaMapper {

  private final Clock clock;

  public StudentCourseJpaMapper(Clock clock) {
    this.clock = clock;
  }

  public StudentCourse toDomain(StudentCourseJpaEntity studentCourseJpaEntity) {

    StudentCourseID studentCourseID = new StudentCourseID(studentCourseJpaEntity.getStudentCourseId());
    StudentID studentID = new StudentID(studentCourseJpaEntity.getStudentId());
    CourseID courseID = new CourseID(studentCourseJpaEntity.getCourseId());

    return StudentCourse.rehydrate(
        studentCourseID,
        studentID,
        courseID,
        clock.instant(),
        null,
        studentCourseJpaEntity.getActive()
    );
  };

  public StudentCourseJpaEntity toJpaEntity(StudentCourse studentCourse) {
    StudentCourseJpaEntity studentCourseJpaEntity = new StudentCourseJpaEntity();

    if (studentCourse.getStudentCourseId() != null) {
      studentCourseJpaEntity.setStudentCourseId(studentCourse.getStudentCourseId().getValue());
    }

    studentCourseJpaEntity.setStudentId(studentCourse.getStudentId().getValue());
    studentCourseJpaEntity.setCourseId(studentCourse.getCourseId().getValue());
    studentCourseJpaEntity.setActive(studentCourse.isActive());
    return studentCourseJpaEntity;
  }
}
