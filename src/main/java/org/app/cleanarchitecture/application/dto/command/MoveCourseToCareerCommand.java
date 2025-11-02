package org.app.cleanarchitecture.application.dto.command;

public class MoveCourseToCareerCommand {

  private Integer courseId;
  private Integer newCareerId;
  private Integer newSemesterLevel;

  public MoveCourseToCareerCommand() {
  }

  public Integer getCourseId() {
    return courseId;
  }

  public void setCourseId(Integer courseId) {
    this.courseId = courseId;
  }

  public Integer getNewCareerId() {
    return newCareerId;
  }

  public void setNewCareerId(Integer newCareerId) {
    this.newCareerId = newCareerId;
  }

  public Integer getNewSemesterLevel() {
    return newSemesterLevel;
  }

  public void setNewSemesterLevel(Integer newSemesterLevel) {
    this.newSemesterLevel = newSemesterLevel;
  }
}
