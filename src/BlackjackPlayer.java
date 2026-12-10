/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 * A human player at the Blackjack table. Each player owns one hand and decides whether to hit or stand by typing H or
 * S.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class BlackjackPlayer extends Player {

    private final Hand hand;
    private final Scanner input;

    /**
     * Creates a player with an empty hand.
     *
     * @param name the player's name
     * @param input where the player's hit/stand answers are read from (System.in during a real game)
     * @throws IllegalArgumentException if the name is null or blank
     */
    public BlackjackPlayer(String name, Scanner input) {
        super(name);
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("A player needs a name.");
        }
        this.hand = new Hand();
        this.input = input;
    }

    /**
     * @return this player's hand
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Asks the player whether they want another card. H means hit and S means stand, in upper or lower case. Any other
     * answer shows an error and asks again. If there is no more input, the player stands.
     *
     * @return true if the player wants to hit, false if they stand
     */
    public boolean wantsToHit() {
        while (input != null) {
            System.out.print(getName() + ", hit or stand? (H/S): ");
            if (!input.hasNextLine()) {
                System.out.println();
                return false;
            }
            String answer = input.nextLine().trim().toUpperCase();
            if (answer.equals("H")) {
                return true;
            }
            if (answer.equals("S")) {
                return false;
            }
            System.out.println("Please enter H to hit or S to stand.");
        }
        return false;
    }

    /**
     * Starts this player's turn by showing whose turn it is.
     */
    @Override
    public void play() {
        System.out.println();
        System.out.println("--- " + getName() + "'s turn ---");
    }
}
