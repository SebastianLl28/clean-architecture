package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.CareerJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Alonso
 */
public interface CareerJpaRepository extends JpaRepository<CareerJpaEntity, Integer> {
}
