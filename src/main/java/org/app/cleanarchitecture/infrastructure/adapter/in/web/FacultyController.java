package org.app.cleanarchitecture.infrastructure.adapter.in.web;

import jakarta.validation.Valid;
import org.app.cleanarchitecture.application.dto.command.CreateFacultyCommand;
import org.app.cleanarchitecture.application.dto.command.UpdateFacultyCommand;
import org.app.cleanarchitecture.application.dto.response.FacultyResponse;
import org.app.cleanarchitecture.application.port.in.CreateFacultyUseCase;
import org.app.cleanarchitecture.application.port.in.GetAllFacultyUseCase;
import org.app.cleanarchitecture.application.port.in.UpdateFacultyUseCase;
import org.app.cleanarchitecture.infrastructure.adapter.in.web.config.ApiConstants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Alonso
 */
@RestController
@RequestMapping(ApiConstants.API_PREFIX)
public class FacultyController {

  private final GetAllFacultyUseCase getAllFacultyUseCase;
  private final CreateFacultyUseCase createFacultyUseCase;
  private final UpdateFacultyUseCase updateFacultyUseCase;

  public FacultyController(GetAllFacultyUseCase getAllFacultyUseCase, CreateFacultyUseCase createFacultyUseCase, UpdateFacultyUseCase updateFacultyUseCase) {
    this.getAllFacultyUseCase = getAllFacultyUseCase;
    this.createFacultyUseCase = createFacultyUseCase;
    this.updateFacultyUseCase = updateFacultyUseCase;
  }

  @GetMapping("/faculty")
  public ResponseEntity<List<FacultyResponse>> findAll() {
    List<FacultyResponse> facultyResponseList = getAllFacultyUseCase.findAll();
    return ResponseEntity.ok(facultyResponseList);
  }

  @PostMapping("/faculty")
  public ResponseEntity<FacultyResponse> createFaculty(@RequestBody CreateFacultyCommand createFacultyCommand) {
    FacultyResponse facultyResponse = createFacultyUseCase.createFaculty(createFacultyCommand);
    return ResponseEntity.ok(facultyResponse);
  }

  @PutMapping("/faculty/{id}")
  public ResponseEntity<FacultyResponse> updateFaculty(@Valid @RequestBody UpdateFacultyCommand updateFacultyCommand, @PathVariable Integer id) {
    FacultyResponse facultyResponse = updateFacultyUseCase.updateFaculty(updateFacultyCommand, id);
    return ResponseEntity.ok(facultyResponse);
  }

}
