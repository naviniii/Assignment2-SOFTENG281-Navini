package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";

  public Game() {}

  Integer numOfRounds = 0;
  Integer roundCounter = 1;
  Colour firstColour;
  Colour secondColour;
  String namePlayer;

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    numOfRounds = numRounds;
  }

  public void play() {
    MessageCli.START_ROUND.printMessage(roundCounter, numOfRounds);
    // possibly use mod? if i need to find multiples of 3
    if (roundCounter % 3 == 0) {
      MessageCli.PRINT_POWER_COLOUR.printMessage(Colour.getRandomColourForPowerColour());
    }
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    String input = Utils.scanner.nextLine();
    // Colour inputColour = Colour.fromInput(input);
    String[] inputs = input.split(" ");

    while (inputs.length < 2
        || inputs.length > 2
        || Colour.fromInput(inputs[0]) == null
        || Colour.fromInput(inputs[1]) == null) {
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
      input = Utils.scanner.nextLine();
      inputs = input.split(" ");
    }
    // firstColour = Colour.fromInput(inputs[0]);
    // secondColour = Colour.fromInput(inputs[1]);
    // while (Colour.fromInput(inputs[0]) == null || Colour.fromInput(inputs[1]) == null) {
    //   MessageCli.INVALID_HUMAN_INPUT.printMessage();
    //   input = Utils.scanner.nextLine();
    //   inputs = input.split(" ");
    // }
    firstColour = Colour.fromInput(inputs[0]);
    secondColour = Colour.fromInput(inputs[1]);
    MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, firstColour, secondColour);

    // if (firstColour != null && secondColour != null) {
    //   MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, firstColour, secondColour);
    // } else {
    //   MessageCli.INVALID_HUMAN_INPUT.printMessage();
    // }
    roundCounter++;
    // if (inputs.length > 2 || inputs.length < 2) {
    //   MessageCli.INVALID_HUMAN_INPUT.printMessage();
    //   input = Utils.scanner.nextLine();
    // } else {
    //   firstColour = Colour.fromInput(inputs[0]);
    //   secondColour = Colour.fromInput(inputs[1]);
    //   if (firstColour != null && secondColour != null) {
    //     MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, firstColour, secondColour);
    //   } else {
    //     MessageCli.INVALID_HUMAN_INPUT.printMessage();
    //   }
    //   roundCounter++;
    // }
  }

  public void showStats() {}
}
