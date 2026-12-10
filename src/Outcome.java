/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * The result of one round for one player, compared with the dealer.
 *
 * @author Ibraheem Khan, December 2026
 */
public enum Outcome {
    /** The player won with a Blackjack (an Ace and a 10-value card). */
    BLACKJACK("wins with a Blackjack!"),
    /** The player won. */
    WIN("wins!"),
    /** The player lost. */
    LOSS("loses."),
    /** The player tied the dealer. */
    PUSH("pushes (tie).");

    private final String message;

    /**
     * @param message the text shown after the player's name when the result is announced
     */
    Outcome(String message) {
        this.message = message;
    }

    /**
     * @return the text shown after the player's name, for example "wins!"
     */
    public String getMessage() {
        return message;
    }
}
