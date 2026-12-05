package io.javafx.whitewoodcity;

public abstract class JsonFileImpl implements JsonFile{
  private final String filename;

  public JsonFileImpl(String filename) {
    this.filename = filename;
  }

  @Override
  public String getFileName() {
    return filename;
  }
}
