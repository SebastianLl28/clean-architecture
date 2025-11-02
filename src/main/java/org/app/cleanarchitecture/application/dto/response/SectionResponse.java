package org.app.cleanarchitecture.application.dto.response;

import java.util.Date;

public class SectionResponse {

  private Integer id;
  private TeacherResponse teacher;
  private CourseResponse course;
  private String sectionCode;
  private Integer maxCapacity;
  private boolean active;
  private Date createdAt;

  public SectionResponse() {
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public TeacherResponse getTeacher() {
    return teacher;
  }

  public void setTeacher(TeacherResponse teacher) {
    this.teacher = teacher;
  }

  public CourseResponse getCourse() {
    return course;
  }

  public void setCourse(CourseResponse course) {
    this.course = course;
  }

  public String getSectionCode() {
    return sectionCode;
  }

  public void setSectionCode(String sectionCode) {
    this.sectionCode = sectionCode;
  }

  public Integer getMaxCapacity() {
    return maxCapacity;
  }

  public void setMaxCapacity(Integer maxCapacity) {
    this.maxCapacity = maxCapacity;
  }

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

  public Date getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Date createdAt) {
    this.createdAt = createdAt;
  }
}
