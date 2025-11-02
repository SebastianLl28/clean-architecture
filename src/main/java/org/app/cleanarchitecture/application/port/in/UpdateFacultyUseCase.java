package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.UpdateFacultyCommand;
import org.app.cleanarchitecture.application.dto.response.FacultyResponse;

/**
 * @author Alonso
 */
public interface UpdateFacultyUseCase {
  FacultyResponse updateFaculty(UpdateFacultyCommand updateFacultyCommand, Integer id);
}
