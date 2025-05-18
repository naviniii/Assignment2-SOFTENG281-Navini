package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements GameStrategy {
  @Override
  public Colour getAiColour() {
    Colour aiColour = Colour.getRandomColourForAi();
    return aiColour;
  }
}
