package org.app.cleanarchitecture.application.dto.command;

public class ChangeSectionCodeCommand {

  private String sectionId;
  private String newCode;
  private String academicPeriod;

  public ChangeSectionCodeCommand() {
  }

  public String getSectionId() {
    return sectionId;
  }

  public void setSectionId(String sectionId) {
    this.sectionId = sectionId;
  }

  public String getNewCode() {
    return newCode;
  }

  public void setNewCode(String newCode) {
    this.newCode = newCode;
  }

  public String getAcademicPeriod() {
    return academicPeriod;
  }

  public void setAcademicPeriod(String academicPeriod) {
    this.academicPeriod = academicPeriod;
  }
}
