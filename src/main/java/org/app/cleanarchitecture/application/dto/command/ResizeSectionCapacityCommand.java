package org.app.cleanarchitecture.application.dto.command;

public class ResizeSectionCapacityCommand {

  private String sectionId;
  private Integer newCapacity;

  public ResizeSectionCapacityCommand() {
  }

  public String getSectionId() {
    return sectionId;
  }

  public void setSectionId(String sectionId) {
    this.sectionId = sectionId;
  }

  public Integer getNewCapacity() {
    return newCapacity;
  }

  public void setNewCapacity(Integer newCapacity) {
    this.newCapacity = newCapacity;
  }
}
