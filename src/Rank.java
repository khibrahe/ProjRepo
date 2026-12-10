/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * The thirteen ranks of a standard playing card and their Blackjack values. Number cards are worth their number, face
 * cards are worth 10, and an Ace is stored as 11 (Hand lowers it to 1 when 11 would bust the hand).
 *
 * @author Ibraheem Khan, December 2026
 */
public enum Rank {
    ACE(11), TWO(2), THREE(3), FOUR(4), FIVE(5), SIX(6), SEVEN(7),
    EIGHT(8), NINE(9), TEN(10), JACK(10), QUEEN(10), KING(10);

    private final int value;

    /**
     * Creates a rank with its Blackjack value.
     *
     * @param value the number of points this rank is worth
     */
    Rank(int value) {
        this.value = value;
    }

    /**
     * @return the number of points this rank is worth (11 for an Ace)
     */
    public int getValue() {
        return value;
    }

    /**
     * @return the rank in title case, for example "Queen"
     */
    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
