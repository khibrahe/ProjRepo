/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 * Starts the Blackjack game from the console.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class GameRunner {

    /**
     * Creates a game that reads from the keyboard and plays it.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BlackjackGame game = new BlackjackGame(input);
        game.play();
    }
}
