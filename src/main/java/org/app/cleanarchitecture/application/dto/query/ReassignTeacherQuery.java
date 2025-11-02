package org.app.cleanarchitecture.application.dto.query;

public class ReassignTeacherQuery {
  private Integer sectionId;
  private Integer newTeacherId;
  private Integer courseId;

  public ReassignTeacherQuery() {
  }

  public Integer getSectionId() {
    return sectionId;
  }

  public void setSectionId(Integer sectionId) {
    this.sectionId = sectionId;
  }

  public Integer getNewTeacherId() {
    return newTeacherId;
  }

  public void setNewTeacherId(Integer newTeacherId) {
    this.newTeacherId = newTeacherId;
  }

  public Integer getCourseId() {
    return courseId;
  }

  public void setCourseId(Integer courseId) {
    this.courseId = courseId;
  }
}
