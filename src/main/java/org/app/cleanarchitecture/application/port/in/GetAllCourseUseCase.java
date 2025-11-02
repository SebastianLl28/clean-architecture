package org.app.cleanarchitecture.application.port.in;

import org.app.cleanarchitecture.application.dto.response.CourseResponse;

import java.util.List;

/**
 * @author Alonso
 */
public interface GetAllCourseUseCase {
  List<CourseResponse> findAll();
}

