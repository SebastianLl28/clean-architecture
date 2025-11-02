package org.app.cleanarchitecture.application.dto.command;

public class ActivateSectionCommand {

  private Long sectionId;

  public ActivateSectionCommand() {
  }

  public Long getSectionId() {
    return sectionId;
  }

  public void setSectionId(Long sectionId) {
    this.sectionId = sectionId;
  }
}
