package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.CreateStudentCommand;
import org.app.cleanarchitecture.application.dto.response.StudentResponse;

/**
 * @author Alonso
 */
public interface CreateStudentUseCase {

  StudentResponse createStudent(CreateStudentCommand createStudentCommand);

}
