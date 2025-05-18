package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements GameStrategy {
  public Colour getAiColour() {
    Colour AiColour = Colour.getRandomColourForAi();
    return AiColour;
  }
}
