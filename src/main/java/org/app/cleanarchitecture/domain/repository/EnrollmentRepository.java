package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Enrollment;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.EnrollmentID;
import org.app.cleanarchitecture.domain.model.valueobjects.SectionID;
import org.app.cleanarchitecture.domain.model.valueobjects.StudentID;

public interface EnrollmentRepository {
  EnrollmentID nextId();
  Enrollment mustGet(EnrollmentID id);
  void save(Enrollment enrollment);
  int countBySection(SectionID sectionId);
  boolean existsByStudentAndCourseAndPeriod(StudentID studentId, CourseID courseId, String period);
}
