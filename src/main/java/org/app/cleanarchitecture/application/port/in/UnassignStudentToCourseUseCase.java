package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.UnassignStudentToCourseCommand;

/**
 * @author Alonso
 */
public interface UnassignStudentToCourseUseCase {

  void unassignStudentFromCourse(UnassignStudentToCourseCommand unassignStudentToCourseCommand);

}
