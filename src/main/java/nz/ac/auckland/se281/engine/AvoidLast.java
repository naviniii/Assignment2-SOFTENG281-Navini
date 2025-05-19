package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLast implements GameStrategy {
  Colour userColour;

  @Override
  public Colour getAiColour() {
    Colour aiColour = Colour.getRandomColourExcluding(userColour);
    return aiColour;
  }
}
