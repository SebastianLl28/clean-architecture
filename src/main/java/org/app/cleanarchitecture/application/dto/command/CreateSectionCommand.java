package org.app.cleanarchitecture.application.dto.command;

public class CreateSectionCommand {

  private String sectionId;
  private String courseId;
  private String teacherId;
  private String code;
  private Integer capacity;
  private String academicPeriod;

  public CreateSectionCommand() {
  }

  public String getSectionId() {
    return sectionId;
  }

  public void setSectionId(String sectionId) {
    this.sectionId = sectionId;
  }

  public String getCourseId() {
    return courseId;
  }

  public void setCourseId(String courseId) {
    this.courseId = courseId;
  }

  public String getTeacherId() {
    return teacherId;
  }

  public void setTeacherId(String teacherId) {
    this.teacherId = teacherId;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public Integer getCapacity() {
    return capacity;
  }

  public void setCapacity(Integer capacity) {
    this.capacity = capacity;
  }

  public String getAcademicPeriod() {
    return academicPeriod;
  }

  public void setAcademicPeriod(String academicPeriod) {
    this.academicPeriod = academicPeriod;
  }
}
