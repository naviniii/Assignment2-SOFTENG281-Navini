package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;

public class Game {
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  Integer numOfRounds = 0;
  Integer roundCounter = 1;
  String firstLetter = "";

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    numOfRounds = numRounds;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(roundCounter, numOfRounds);
    roundCounter++;
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();
    input = input.toUpperCase().trim();
    firstLetter = input.substring(0, 1);
    if (firstLetter.contains("RGBY")) {

    } else {
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
    }
  }

  public void showStats() {}
}
