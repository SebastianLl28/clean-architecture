package org.app.cleanarchitecture.infrastructure.adapter.in.web;

import org.app.cleanarchitecture.application.dto.command.CreateStudentCommand;
import org.app.cleanarchitecture.application.dto.response.StudentResponse;
import org.app.cleanarchitecture.application.port.in.CreateStudentUseCase;
import org.app.cleanarchitecture.application.port.in.GetAllStudentUseCase;
import org.app.cleanarchitecture.infrastructure.adapter.in.web.config.ApiConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Alonso
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX)
public class StudentController {

  private final GetAllStudentUseCase getAllStudentUseCase;
  private final CreateStudentUseCase createStudentUseCase;

  public StudentController(GetAllStudentUseCase getAllStudentUseCase, CreateStudentUseCase createStudentUseCase) {
    this.getAllStudentUseCase = getAllStudentUseCase;
    this.createStudentUseCase = createStudentUseCase;
  }


  @GetMapping("/student")
  public ResponseEntity<List<StudentResponse>> findAll() {
    List<StudentResponse> studentResponseList = getAllStudentUseCase.findAll();
    return ResponseEntity.ok(studentResponseList);
  }

  @PostMapping("/student")
  public ResponseEntity<StudentResponse> createStudent(@RequestBody CreateStudentCommand createStudentCommand) {
    StudentResponse createdStudent = createStudentUseCase.createStudent(createStudentCommand);
    return ResponseEntity.ok(createdStudent);
  }
}
