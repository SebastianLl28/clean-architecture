package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.command.CreateCourseCommand;
import org.app.cleanarchitecture.application.dto.response.CourseResponse;

/**
 * @author Alonso
 */
public interface CreateCourseUseCase {

  CourseResponse createCourse(CreateCourseCommand createCourseCommand);

}
