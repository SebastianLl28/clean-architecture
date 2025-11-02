package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.CourseJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * @author Alonso
 */
public interface CourseJpaRepository extends JpaRepository<CourseJpaEntity, Integer> {

  @Query("SELECT c FROM CourseJpaEntity c WHERE c.careerId = :careerId AND c.active = true")
  List<CourseJpaEntity> findAllByCareerIdAndActiveIsFalse(Integer careerId);
}
