package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class MediumDifficulty implements DifficultyLevels {
  private RandomStrategy strategy;
  private AvoidLast avoidLast;

  public MediumDifficulty() {
    this.strategy = new RandomStrategy();
    this.avoidLast = new AvoidLast();
  }

  public Colour getAi() {
    return strategy.getAiColour();
  }

  public Colour getColourExclude(Colour colour) {
    avoidLast.setUserColour(colour);
    return avoidLast.getAiColour();
  }
}
