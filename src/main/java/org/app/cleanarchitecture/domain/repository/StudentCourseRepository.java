package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.StudentCourse;

import java.util.List;
import java.util.Optional;

/**
 * @author Alonso
 */
public interface StudentCourseRepository {

  List<StudentCourse> findByStudentId(Integer studentId);

  List<StudentCourse> findByCourseId(Integer courseId);

  StudentCourse save(StudentCourse studentCourse);

  StudentCourse findByStudentIdAndCourseId(Integer studentId, Integer courseId);
}
