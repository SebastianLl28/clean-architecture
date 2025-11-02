package org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.repository;

import org.app.cleanarchitecture.infrastructure.adapter.out.persistence.jpa.entity.FacultyJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

/**
 * @author Alonso
 */
public interface FacultyJpaRepository extends JpaRepository<FacultyJpaEntity, Integer> {

  List<FacultyJpaEntity> findAllByFacultyIdIn(Collection<Integer> facultyIds);

  boolean existsByNameIgnoreCase(String name);

  boolean existsByNameIgnoreCaseAndFacultyIdNot(String name, Integer facultyId);
}
