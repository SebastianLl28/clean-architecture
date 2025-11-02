package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Grade;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.GradeID;
import org.app.cleanarchitecture.domain.model.valueobjects.Score;
import org.app.cleanarchitecture.domain.model.valueobjects.StudentID;

import java.util.List;

public interface GradeRepository {
  void save(Grade grade);
  Grade mustGet(GradeID id);
  boolean hasApprovedAll(StudentID studentId, List<CourseID> requiredCourses, Score passingThreshold);
}
