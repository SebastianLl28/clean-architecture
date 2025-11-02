package org.app.cleanarchitecture.application.dto.query;

public class CareersByFacultyQuery {

  private Integer facultyId;
  private Boolean onlyActive;

  public CareersByFacultyQuery() {
  }

  public Integer getFacultyId() {
    return facultyId;
  }

  public void setFacultyId(Integer facultyId) {
    this.facultyId = facultyId;
  }

  public Boolean getOnlyActive() {
    return onlyActive;
  }

  public void setOnlyActive(Boolean onlyActive) {
    this.onlyActive = onlyActive;
  }
}
