package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLast implements GameStrategy {
  private Colour userColour;

  public Colour setUserColour(Colour userColour) {
    this.userColour = userColour;
    return userColour;
  }

  @Override
  public Colour getAiColour() {
    Colour aiColour = Colour.getRandomColourExcluding(userColour);
    return aiColour;
  }
}
