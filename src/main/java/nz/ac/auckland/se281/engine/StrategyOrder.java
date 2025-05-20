package nz.ac.auckland.se281.engine;

public class StrategyOrder {
  private GameStrategy gameStrategy;
  public GameStrategy currenStrategy;

  // private DifficultyLevels difficultyLevel;
  // private RandomStrategy randomStrategy;
  // private AvoidLast avoidLastStrategy;

  public StrategyOrder() {
    // this.difficultyLevel = difficultyLevel;
    // this.randomStrategy = new RandomStrategy();
    // this.avoidLastStrategy = new AvoidLast();
    // setStrategy(randomStrategy);
  }

  public void setStrategy(GameStrategy gameStrategy) {
    currenStrategy = gameStrategy;
  }

  public void changeStrategy() {
    gameStrategy.getAiColour();
  }
}
