package org.app.cleanarchitecture.application.mapper;

import org.app.cleanarchitecture.application.dto.response.CareerResponse;
import org.app.cleanarchitecture.application.dto.response.CourseSummaryResponse;
import org.app.cleanarchitecture.application.dto.response.FacultySummaryResponse;
import org.app.cleanarchitecture.domain.model.Career;
import org.app.cleanarchitecture.domain.model.Course;
import org.app.cleanarchitecture.domain.model.Faculty;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

/**
 * @author Alonso
 */
@Component
public class CareerMapper {

  private final CourseMapper courseMapper;

  public CareerMapper(CourseMapper courseMapper) {
    this.courseMapper = courseMapper;
  }

  public CareerResponse toResponse(Career career, Faculty faculty, List<Course> courseList) {
    CareerResponse response = new CareerResponse();
    response.setId(career.getId().getValue());
    response.setName(career.getName());
    response.setDescription(career.getDescription());
    response.setSemesterLength(career.getSemesterLength());
    response.setDegreeAwarded(career.getDegreeAwarded().getValue());
    response.setRegistrationDate(career.getRegistrationDate());
    response.setActive(career.isActive());

    FacultySummaryResponse facultySummaryResponse = new FacultySummaryResponse();
    facultySummaryResponse.setId(faculty.getId().getValue());
    facultySummaryResponse.setName(faculty.getName());

    response.setFaculty(facultySummaryResponse);

    List<CourseSummaryResponse> courseSummaryResponseList = courseList.stream().map(courseMapper::toSummaryResponse).toList();

    response.setCourseList(courseSummaryResponseList);

    return response;
  }

}
