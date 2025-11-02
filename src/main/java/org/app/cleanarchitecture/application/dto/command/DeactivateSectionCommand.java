package org.app.cleanarchitecture.application.dto.command;

public class DeactivateSectionCommand {

  private Long sectionId;

  public DeactivateSectionCommand() {
  }

  public Long getSectionId() {
    return sectionId;
  }

  public void setSectionId(Long sectionId) {
    this.sectionId = sectionId;
  }

}
