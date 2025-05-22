package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements DifficultyLevels {
  private GameStrategy strategy;

  public EasyDifficulty() {
    this.strategy = new RandomStrategy();
  }

  @Override
  public Colour getColourForAi() {
    return strategy.getAiColour();
  }
}
