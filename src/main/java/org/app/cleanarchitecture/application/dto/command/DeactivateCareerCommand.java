package org.app.cleanarchitecture.application.dto.command;

public class DeactivateCareerCommand {
  private Integer careerId;

  public DeactivateCareerCommand() {
  }

  public Integer getCareerId() {
    return careerId;
  }

  public void setCareerId(Integer careerId) {
    this.careerId = careerId;
  }
}
