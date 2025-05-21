package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;

public class DifficultyFactory {
  // this Factory design pattern will switch the case depending on which level was selected by the
  // user.
  public static DifficultyLevels createDifficulty(Difficulty difficultyLevel) {

    switch (difficultyLevel) {
      // if case is easy, it will create a new EasyDifficulty()
      case EASY:
        return new EasyDifficulty();

      case MEDIUM:
        // if case is medium it will create a new MediumDifficulty()
        return new MediumDifficulty();

      case HARD:
        // if case is hard it will create a new HardDifficulty()
        return new HardDifficulty();

      default:
        System.err.println("Wrong difficulty type");
        System.exit(0);
    }
    return null;
  }
}
