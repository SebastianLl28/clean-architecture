package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.CreateFacultyCommand;
import org.app.cleanarchitecture.application.dto.response.FacultyResponse;

/**
 * @author Alonso
 */
public interface CreateFacultyUseCase {

  FacultyResponse createFaculty(CreateFacultyCommand createFacultyCommand);

}
