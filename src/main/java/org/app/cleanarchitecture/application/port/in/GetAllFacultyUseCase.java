package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.response.FacultyResponse;

import java.util.List;

/**
 * @author Alonso
 */
public interface GetAllFacultyUseCase {
  List<FacultyResponse> findAll();
}
