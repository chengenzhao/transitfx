package io.javafx.whitewoodcity.transition;

import static io.javafx.whitewoodcity.jvg.JsonKeys.DEFAULT_ACTION_NAME;

public enum FrameJsonKeys {
  DURATION("duration"),
  START_FRAME("startFrame"),
  END_FRAME("endFrame"),
  AUTO_REVERSE("autoReverse"),
  DEFAULT_TRANSITION_NAME(DEFAULT_ACTION_NAME.key())
  ;

  private final String key;

  FrameJsonKeys(final String key) {
    this.key = key;
  }

  public String key() {
    return key;
  }
}
