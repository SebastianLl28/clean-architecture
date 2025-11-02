package org.app.cleanarchitecture.domain.service;

import org.app.cleanarchitecture.domain.exception.ValidationException;
import org.app.cleanarchitecture.domain.model.Career;
import org.app.cleanarchitecture.domain.repository.CareerRepository;

public class CareerPolicyService {
  private final CareerRepository careers;

  public CareerPolicyService(CareerRepository careers) {
    this.careers = careers;
  }

  public void assertCanDeactivate(Integer careerId) {
    long activeCourses = careers.countActiveCourses(careerId);
    if (activeCourses > 0) {
      throw new ValidationException("No se puede desactivar la carrera con cursos activos (" + activeCourses + ").");
    }
  }

  public Career deactivate(Integer careerId) {
    Career c = careers.findById(careerId)
        .orElseThrow(() -> new ValidationException("Career inexistente: " + careerId));
    assertCanDeactivate(careerId);
    c.deactivate();
    return careers.save(c);
  }
}
