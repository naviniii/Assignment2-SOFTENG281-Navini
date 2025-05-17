package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class EasyDifficulty implements DifficultyLevels {

  public EasyDifficulty() {}

  public Colour getAiColour() {
    Colour AiColour = Colour.getRandomColourForAi();
    return AiColour;
  }
}
