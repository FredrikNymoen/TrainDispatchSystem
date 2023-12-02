package edu.ntnu.stud.utility;

/**
 * This class contains ANSI codes for terminal output.
 *
 * @author Fredrik Nymoen
 * @version v1.5.0 (2023-11-28)
 */
public class ColorPrint {
  /**
   * Private constructor to prevent instantiation.
   */
  private ColorPrint() {
  }

  public static final String ANSI_RESET = "\u001B[0m"; //resets the text in terminal
  public static final String ANSI_RED = "\u001B[31m"; //sets the text color to red
  public static final String ANSI_YELLOW = "\u001B[93m"; //sets the text color to yellow
  public static final String ANSI_WHITE = "\u001B[97m"; //sets the text color to white
  public static final String ANSI_STRIKETHROUGH = "\u001B[9m"; //strikes through the text
  public static final String ANSI_BOLD = "\u001B[1m"; //makes the text bold
  public static final String ANSI_UNDERLINE = "\u001B[4m"; //underlines the text
  public static final String ANSI_BLACK_BACKGROUND = "\u001B[40m"; //background color turns black

}
