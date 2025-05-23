package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";

  private int numOfRounds = 0;
  private int roundCounter = 1;
  private Colour firstColour;
  private Colour secondColour;
  private String namePlayer;
  private Colour powerColour;
  private Colour aiColourFirst;
  private Colour aiColourSecond;
  private Difficulty difficultyLevel;
  private int aiPoints;
  private int playerPoints;
  private boolean powerRound = false;
  private ArrayList<Colour> userColourList = new ArrayList<Colour>();
  private StrategyOrder strategyType = new StrategyOrder();
  private RandomStrategy randomStrategy = new RandomStrategy();
  private AvoidLast avoidLast = new AvoidLast();
  private int redCounter = 0;
  private int greenCounter = 0;
  private int blueCounter = 0;
  private int yellowCounter = 0;
  private LeastUsed leastUsed = new LeastUsed();
  private boolean aiWin = false;
  private boolean newGame = false;

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // creating a new game
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    numOfRounds = numRounds;
    DifficultyFactory.createDifficulty(difficulty);
    difficultyLevel = difficulty;
    aiPoints = 0;
    playerPoints = 0;
    userColourList.clear();
    newGame = true;
    roundCounter = 1;
  }

  public void play() {
    if (!newGame) {
      MessageCli.GAME_NOT_STARTED.printMessage();
    } else {
      MessageCli.START_ROUND.printMessage(roundCounter, numOfRounds);
      // possibly use mod? if i need to find multiples of 3

      MessageCli.ASK_HUMAN_INPUT.printMessage();
      String input = Utils.scanner.nextLine();
      String[] inputs = input.trim().split(" ");

      // checking if the input is valid - checking if input is part of the accepted colours and if
      // they are inputting the correct number of colours.
      while (inputs.length < 2
          || inputs.length > 2
          || Colour.fromInput(inputs[0]) == null
          || Colour.fromInput(inputs[1]) == null) {
        MessageCli.INVALID_HUMAN_INPUT.printMessage();
        input = Utils.scanner.nextLine();
        inputs = input.split(" ");
      }
      firstColour = Colour.fromInput(inputs[0]);
      secondColour = Colour.fromInput(inputs[1]);
      MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, firstColour, secondColour);

      if (difficultyLevel == Difficulty.EASY) {
        strategyType.setStrategy(randomStrategy);
        easyLevel();
      }
      if (difficultyLevel == Difficulty.MEDIUM) {
        if (roundCounter == 1) {
          strategyType.setStrategy(randomStrategy);
          easyLevel();
        } else {
          strategyType.setStrategy(avoidLast);
          mediumLevel();
        }
      }
      if (difficultyLevel == Difficulty.HARD) {
        if (roundCounter == 1 || roundCounter == 2) {
          strategyType.setStrategy(randomStrategy);
          easyLevel();
        } else if (roundCounter == 3) {
          strategyType.setStrategy(leastUsed);
          hardLevel();
        } else {
          if (!aiWin) {
            switchStrategy();
          }
          hardLevel();
        }
      }
      if (roundCounter % 3 == 0) {
        powerRound = true;
        powerColour = Colour.getRandomColourForPowerColour();
        MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
      }
      // if both the AI and the player guess each other correctly
      if (firstColour == aiColourSecond && secondColour == aiColourFirst) {
        if (powerRound && secondColour == powerColour && aiColourSecond == powerColour) {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 3);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 3);
          aiPoints = aiPoints + 3;
          playerPoints = playerPoints + 3;

        } else {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 1);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 1);
          aiPoints++;
          playerPoints++;
        }
        aiWin = true;
        powerRound = false;

        // if the AI guesses correctly
      } else if (firstColour == aiColourSecond && secondColour != aiColourFirst) {
        if (powerRound && aiColourSecond == powerColour) {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 3);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 0);
          aiPoints = aiPoints + 3;
        } else {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 1);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 0);
          aiPoints++;
        }
        aiWin = true;
        powerRound = false;

        // if the human player guesses correctly
      } else if (firstColour != aiColourSecond && secondColour == aiColourFirst) {
        if (powerRound && secondColour == powerColour) {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 0);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 3);
          playerPoints = playerPoints + 3;

        } else {
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 0);
          MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 1);
          playerPoints++;
        }
        aiWin = false;
        powerRound = false;
        // if neither guess correctly.
      } else {
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, 0);
        MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, 0);
        aiWin = false;
        powerRound = false;
      }
      userColourList.add(firstColour);
      if (roundCounter == numOfRounds) {
        showStats();
        newGame = false;
      } else {
        roundCounter++;
      }
    }
  }

  public void easyLevel() {
    // this will create an easy difficulty level and the AI will pick a colour randomly.
    EasyDifficulty easyDifficulty = new EasyDifficulty();
    aiColourFirst = easyDifficulty.getColourForAi();
    aiColourSecond = easyDifficulty.getColourForAi();
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiColourFirst, aiColourSecond);
  }

  public void mediumLevel() {
    // this will pick the difficulty level and the AI will avoid picking the last used colour
    MediumDifficulty mediumDifficulty = new MediumDifficulty();
    aiColourFirst = mediumDifficulty.getColourForAi();
    aiColourSecond =
        mediumDifficulty.getColourExclude((userColourList.get(userColourList.size() - 1)));
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiColourFirst, aiColourSecond);
  }

  public void hardLevel() {
    // this method picks the hard level and will switch between least used method and avoidLast
    // method.
    HardDifficulty hard = new HardDifficulty();
    aiColourFirst = hard.getColourForAi();
    if (strategyType.getCurrentStrategy() == leastUsed) {
      aiColourSecond = findingLeastUsedColour();
    } else if (strategyType.getCurrentStrategy() == avoidLast) {
      aiColourSecond = hard.getColourExclude((userColourList.get(userColourList.size() - 1)));
    }
    MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiColourFirst, aiColourSecond);
  }

  public Colour findingLeastUsedColour() {
    // finding the least used colour that the player has had.
    redCounter = 0;
    greenCounter = 0;
    blueCounter = 0;
    yellowCounter = 0;
    // resetting all colour counters to 0, to make sure it is counting the right number of colour
    // values.
    for (Colour colour : userColourList) {
      if (colour == Colour.RED) {
        redCounter++;
      } else if (colour == Colour.GREEN) {
        greenCounter++;
      } else if (colour == Colour.BLUE) {
        blueCounter++;
      } else if (colour == Colour.YELLOW) {
        yellowCounter++;
      }
    }
    leastUsed.setCounters(redCounter, greenCounter, blueCounter, yellowCounter);
    return leastUsed.getAiColour();
  }

  public void switchStrategy() {
    // switching between leastUsed and avoidLast
    if (strategyType.getCurrentStrategy() == leastUsed) {
      strategyType.setStrategy(avoidLast);
    } else {
      strategyType.setStrategy(leastUsed);
    }
  }

  public void showStats() {
    // showing the stats of the game.
    if (!newGame) {
      MessageCli.GAME_NOT_STARTED.printMessage();
    } else {

      // count points
      MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, playerPoints);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiPoints);
      if (roundCounter == numOfRounds) {
        MessageCli.PRINT_END_GAME.printMessage();
        if (playerPoints > aiPoints) {
          MessageCli.PRINT_WINNER_GAME.printMessage(namePlayer);
        } else if (aiPoints > playerPoints) {
          MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME);
        } else {
          MessageCli.PRINT_TIE_GAME.printMessage();
        }
      }
    }
  }
}
