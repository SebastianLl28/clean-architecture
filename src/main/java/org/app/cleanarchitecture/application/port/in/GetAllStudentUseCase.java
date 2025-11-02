package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.response.StudentResponse;

import java.util.List;

/**
 * @author Alonso
 */
public interface GetAllStudentUseCase {

  List<StudentResponse> findAll();

}
