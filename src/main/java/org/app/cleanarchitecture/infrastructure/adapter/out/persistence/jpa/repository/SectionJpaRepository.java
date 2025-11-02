package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.SectionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Alonso
 */
public interface SectionJpaRepository extends JpaRepository<SectionJpaEntity, Integer> {
}
