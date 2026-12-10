/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * A single playing card with a rank and a suit. A card cannot change after it is created.
 *
 * @author Ibraheem Khan, December 2026
 */
public class BlackjackCard extends Card {

    private final Rank rank;
    private final Suit suit;

    /**
     * Creates a card with the given rank and suit.
     *
     * @param rank the card's rank, such as ACE or KING
     * @param suit the card's suit, such as HEARTS
     * @throws IllegalArgumentException if the rank or suit is null
     */
    public BlackjackCard(Rank rank, Suit suit) {
        if (rank == null || suit == null) {
            throw new IllegalArgumentException("A card needs both a rank and a suit.");
        }
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * @return the card's rank
     */
    public Rank getRank() {
        return rank;
    }

    /**
     * @return the card's suit
     */
    public Suit getSuit() {
        return suit;
    }

    /**
     * Gets the card's Blackjack value from its rank. An Ace returns 11; Hand decides when to count it as 1.
     *
     * @return the card's value
     */
    public int getValue() {
        return rank.getValue();
    }

    /**
     * @return the card as text, for example "Queen of Hearts"
     */
    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
