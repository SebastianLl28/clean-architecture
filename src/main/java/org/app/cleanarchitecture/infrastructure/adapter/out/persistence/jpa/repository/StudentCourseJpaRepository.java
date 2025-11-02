package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.domain.model.StudentCourse;
import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.StudentCourseJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * @author Alonso
 */
@Repository
public interface StudentCourseJpaRepository extends JpaRepository<StudentCourseJpaEntity, Integer> {
  List<StudentCourseJpaEntity> findByStudentId(Integer studentId);

  List<StudentCourseJpaEntity> findByCourseId(Integer courseId);

  Optional<StudentCourseJpaEntity> findByStudentIdAndCourseId(Integer studentId, Integer courseId);
}
