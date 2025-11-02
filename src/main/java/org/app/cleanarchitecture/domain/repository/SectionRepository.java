package org.app.cleanarchitecture.domain.repository;

import org.app.cleanarchitecture.domain.model.Section;
import org.app.cleanarchitecture.domain.model.valueobjects.CourseID;
import org.app.cleanarchitecture.domain.model.valueobjects.SectionCode;
import org.app.cleanarchitecture.domain.model.valueobjects.SectionID;
import org.app.cleanarchitecture.domain.model.valueobjects.TeacherID;

public interface SectionRepository {

  Section findBySectionId(SectionID id);
  void save(Section section);
  void linkAcademicPeriod(SectionID id, String academicPeriod);
  boolean isUniquePerCourseAndPeriod(CourseID courseId, SectionCode code, String period);
  int countActiveByTeacherAndPeriod(TeacherID teacherId, String period);
  String getAcademicPeriod(SectionID id);

}
