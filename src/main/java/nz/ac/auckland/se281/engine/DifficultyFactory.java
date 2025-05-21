package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class DifficultyFactory {
  // this Factory design pattern will switch the case depending on which level was selected by the
  // user.
  public static DifficultyLevels createDifficulty(Difficulty difficultyLevel) {
    switch (difficultyLevel) {
      case EASY:
        return new EasyDifficulty();

      case MEDIUM:
        return new MediumDifficulty();
      case HARD:
        return new HardDifficulty();

      default:
        System.err.println("Wrong difficulty type");
        System.exit(0);
    }
    return null;
  }
}
