package org.app.cleanarchitecture.application.mapper;

import org.app.cleanarchitecture.application.dto.command.CreateFacultyCommand;
import org.app.cleanarchitecture.application.dto.response.FacultyResponse;
import org.app.cleanarchitecture.domain.model.Faculty;
import org.springframework.stereotype.Component;

import java.time.Clock;

/**
 * @author Alonso
 */
@Component
public class FacultyMapper {

  public FacultyResponse toResponse(Faculty faculty) {
    FacultyResponse response = new FacultyResponse();
    response.setId(faculty.getId().getValue());
    response.setName(faculty.getName());
    response.setLocation(faculty.getLocation());
    response.setActive(faculty.isActive());
    return response;
  }

//  public Faculty toDomain(CreateFacultyCommand command) {
//  }
}
