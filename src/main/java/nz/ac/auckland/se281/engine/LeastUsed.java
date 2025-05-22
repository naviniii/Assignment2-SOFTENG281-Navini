package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsed implements GameStrategy {
  private Integer redCounter;
  private Integer greenCounter;
  private Integer blueCounter;
  private Integer yellowCounter;

  public LeastUsed() {}

  public void setCounters(int red, int green, int blue, int yellow) {
    redCounter = red;
    greenCounter = green;
    blueCounter = blue;
    yellowCounter = yellow;
  }

  @Override
  public Colour getAiColour() {
    // finding the least used colour that the player has had.
    int min = 0;
    Integer[] arrayColourCount = {redCounter, greenCounter, blueCounter, yellowCounter};
    for (int i = 0; i < arrayColourCount.length; i++) {

      if (arrayColourCount[i] < arrayColourCount[min]) {
        min = i;
        // finding the least used colour
      }
    }
    if (min == 0) {
      return Colour.RED;
    } else if (min == 1) {
      return Colour.GREEN;
    } else if (min == 2) {
      return Colour.BLUE;
    } else {
      return Colour.YELLOW;
    }
  }
}
