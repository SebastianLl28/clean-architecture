package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.AssignStudentToCourseCommand;

/**
 * @author Alonso
 */
public interface AssignStudentToCourseUseCase {

  void assignStudentToCourse(AssignStudentToCourseCommand assignStudentToCourseCommand);


}
