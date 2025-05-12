package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;

public class Game {
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  Integer numOfRounds = 0;
  Integer roundCounter = 1;
  String firstWord = "";
  String secondWord = "";
  String namePlayer;

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    numOfRounds = numRounds;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(roundCounter, numOfRounds);
    roundCounter++;
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();
    input = input.toUpperCase().trim();
    String[] inputs = input.split(" ");
    firstWord = inputs[0];
    secondWord = inputs[1];
    if (firstWord.toUpperCase().contains("R")
        || firstWord.toUpperCase().contains("G")
        || firstWord.toUpperCase().contains("B")
        || firstWord.toUpperCase().contains("Y")) {
      MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, firstWord, secondWord);

    } else {
      MessageCli.INVALID_HUMAN_INPUT.printMessage(namePlayer, firstWord, secondWord);
    }
  }

  public void showStats() {}
}
