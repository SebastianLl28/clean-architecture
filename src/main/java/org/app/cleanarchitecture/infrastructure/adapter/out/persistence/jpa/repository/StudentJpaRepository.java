package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.StudentJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @author Alonso
 */
public interface StudentJpaRepository extends JpaRepository<StudentJpaEntity, Integer> {

  @Query("""
    SELECT s
    FROM StudentJpaEntity s
    JOIN StudentCourseJpaEntity sc ON s.studentId = sc.studentId
    WHERE sc.courseId = :courseId AND sc.active = true
    """)
  List<StudentJpaEntity> findAllByCourseId(Integer courseId);

}
