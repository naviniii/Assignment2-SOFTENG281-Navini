package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class HardDifficulty implements DifficultyLevels {
  private RandomStrategy strategy;
  private AvoidLast avoidLast;
  private LeastUsed leastUsed;

  public HardDifficulty() {
    this.strategy = new RandomStrategy();
    this.avoidLast = new AvoidLast();
    this.leastUsed = new LeastUsed();
  }

  @Override
  public Colour getColourForAi() {
    return strategy.getAiColour();
  }

  public Colour getColourExclude(Colour colour) {
    avoidLast.setUserColour(colour);
    return avoidLast.getAiColour();
  }

  public Colour getLeastUsedColour() {
    leastUsed.getAiColour();
    return leastUsed.getAiColour();
  }
}
