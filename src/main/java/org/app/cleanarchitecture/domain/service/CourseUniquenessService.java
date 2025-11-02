package org.app.cleanarchitecture.domain.service;

import org.app.cleanarchitecture.domain.exception.ValidationException;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseCode;
import org.app.cleanarchitecture.domain.repository.CourseRepository;

public class CourseUniquenessService {

  private final CourseRepository courses;

  public CourseUniquenessService(CourseRepository courses) {
    this.courses = courses;
  }

  public void assertUniqueCodeInCareer(Integer careerId, CourseCode code) {
    if (courses.existsByCodeAndCareerId(code, careerId)) {
      throw new ValidationException("Course code ya existe en la carrera.");
    }
  }

}
