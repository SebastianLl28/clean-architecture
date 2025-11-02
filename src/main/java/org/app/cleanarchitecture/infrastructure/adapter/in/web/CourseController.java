package org.app.cleanarchitecture.infrastructure.adapter.in.web;

import org.app.cleanarchitecture.application.dto.command.CreateCourseCommand;
import org.app.cleanarchitecture.application.dto.response.CourseResponse;
import org.app.cleanarchitecture.application.port.in.CreateCourseUseCase;
import org.app.cleanarchitecture.application.port.in.GetAllCourseUseCase;
import org.app.cleanarchitecture.infrastructure.adapter.in.web.config.ApiConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Alonso
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX)
@CrossOrigin(origins = "*")
public class CourseController {

  private final GetAllCourseUseCase getAllCourseUseCase;
  private final CreateCourseUseCase createCourseUseCase;

  public CourseController(GetAllCourseUseCase getAllCourseUseCase, CreateCourseUseCase createCourseUseCase) {
    this.getAllCourseUseCase = getAllCourseUseCase;
    this.createCourseUseCase = createCourseUseCase;
  }

  @GetMapping("/course")
  public ResponseEntity<List<CourseResponse>> findAll() {
    List<CourseResponse> courseResponseList = getAllCourseUseCase.findAll();
    return ResponseEntity.ok(courseResponseList);
  }

  @PostMapping("/course")
  public ResponseEntity<CourseResponse> createCourse(CreateCourseCommand createCourseCommand) {
    CourseResponse courseResponse = createCourseUseCase.createCourse(createCourseCommand);
    return ResponseEntity.ok(courseResponse);
  }

}
