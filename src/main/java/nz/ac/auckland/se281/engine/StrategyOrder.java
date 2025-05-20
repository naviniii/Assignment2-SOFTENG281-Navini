package nz.ac.auckland.se281.engine;

public class StrategyOrder {
  private GameStrategy gameStrategy;

  public StrategyOrder(GameStrategy gameStrategy) {
    this.gameStrategy = gameStrategy;
  }

  public void setStrategy(GameStrategy gameStrategy) {
    this.gameStrategy = gameStrategy;
  }

  public void changeStrategy() {
    gameStrategy.getAiColour();
  }
}
