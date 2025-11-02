package org.app.cleanarchitecture.application.dto.query;

public class CoursesByCareerQuery {
  private Integer careerId;
  private Boolean onlyActive;

  public CoursesByCareerQuery() {
  }

  public Integer getCareerId() {
    return careerId;
  }

  public void setCareerId(Integer careerId) {
    this.careerId = careerId;
  }

  public Boolean getOnlyActive() {
    return onlyActive;
  }

  public void setOnlyActive(Boolean onlyActive) {
    this.onlyActive = onlyActive;
  }
}
