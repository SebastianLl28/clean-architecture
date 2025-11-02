package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.TeacherJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Alonso
 */
public interface TeacherJpaRepository extends JpaRepository<TeacherJpaEntity, Integer> {
}
