/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * The four suits of a standard playing card. Suits do not affect a card's value in Blackjack.
 *
 * @author Ibraheem Khan, December 2026
 */
public enum Suit {
    HEARTS, DIAMONDS, CLUBS, SPADES;

    /**
     * @return the suit in title case, for example "Spades"
     */
    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
