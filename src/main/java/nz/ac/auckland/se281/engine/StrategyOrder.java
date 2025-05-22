package nz.ac.auckland.se281.engine;

public class StrategyOrder {
  private GameStrategy gameStrategy;
  private GameStrategy currenStrategy;

  public StrategyOrder() {}

  public void setStrategy(GameStrategy gameStrategy) {
    currenStrategy = gameStrategy;
  }

  public GameStrategy getCurrentStrategy() {
    return currenStrategy;
  }

  public void changeStrategy() {
    gameStrategy.getAiColour();
  }
}
