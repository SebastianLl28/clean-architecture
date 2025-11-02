package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;

import java.util.List;

public interface PrerequisiteRepository {

  List<CourseID> findRequiredCourseIds(CourseID courseId);

}
