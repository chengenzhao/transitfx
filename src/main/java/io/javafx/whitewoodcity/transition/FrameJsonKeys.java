package io.javafx.whitewoodcity.transition;

public enum FrameJsonKeys {
  DURATION("duration"),
  START_FRAME("startFrame"),
  END_FRAME("endFrame"),
  AUTO_REVERSE("autoReverse"),
  DEFAULT_TRANSITION_NAME("_")
  ;

  private final String key;

  FrameJsonKeys(final String key) {
    this.key = key;
  }

  public String key() {
    return key;
  }
}
