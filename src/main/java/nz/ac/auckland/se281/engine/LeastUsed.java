package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsed implements GameStrategy {
  private Colour userColour;

  @Override
  public Colour getAiColour() {
    return userColour;
  }
}
