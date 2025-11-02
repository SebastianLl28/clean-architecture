package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.PrerequisiteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Alonso
 */
public interface PrerequisiteJpaRepository extends JpaRepository<PrerequisiteJpaEntity, Integer> {
}
