package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.response.CareerResponse;

import java.util.List;

/**
 * @author Alonso
 */
public interface GetAllCareerUseCase {
  List<CareerResponse> findAll();
}
