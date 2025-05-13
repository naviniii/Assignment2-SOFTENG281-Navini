package nz.ac.auckland.se281.engine;

public class DifficultyFactory {
  public static DifficultyLevels createDifficulty(String difficultyLevel) {
    switch (difficultyLevel) {
      case "E":
        return new EasyDifficulty();

      default:
        System.err.println("Wrong difficulty type");
        System.exit(0);
    }
    return null;
  }
}
