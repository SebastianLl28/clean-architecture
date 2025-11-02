package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Career;

import java.util.List;
import java.util.Optional;

public interface CareerRepository {
  Optional<Career> findById(Integer id);
  Career save(Career career);

  List<Career> findAll();
  List<Career> findByFacultyId(Integer facultyId);
  List<Career> findByActive(boolean active);

  long countActiveCourses(Integer careerId);
}
