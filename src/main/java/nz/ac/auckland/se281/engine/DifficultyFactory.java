package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class DifficultyFactory {
  public static DifficultyLevels createDifficulty(Difficulty difficultyLevel) {
    switch (difficultyLevel) {
      case EASY:
        return new EasyDifficulty();

      default:
        System.err.println("Wrong difficulty type");
        System.exit(0);
    }
    return null;
  }
}
