package org.app.cleanarchitecture.domain.service;

import org.app.cleanarchitecture.domain.exception.NotFoundException;
import org.app.cleanarchitecture.domain.exception.ValidationException;
import org.app.cleanarchitecture.domain.repository.CareerRepository;

public class CourseRulesService {

  private final CareerRepository careers;

  public CourseRulesService(CareerRepository careers) { this.careers = careers; }

  public void assertTargetCareerIsActive(Integer careerId, int newLevel) {
    var career = careers.findById(careerId)
        .orElseThrow(() -> new NotFoundException("Career "+careerId+" no existe"));
    if (!career.isActive()) throw new ValidationException("Career destino está inactiva.");
    if (newLevel > career.getSemesterLength())
      throw new ValidationException("semesterLevel excede plan de la career.");
  }

}
