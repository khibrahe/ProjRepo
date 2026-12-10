/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * A standard 52-card deck that cards are dealt from.
 *
 * @author Ibraheem Khan, December 2026
 */
public final class Deck extends GroupOfCards {

    /** The number of cards in a full deck. */
    public static final int FULL_DECK_SIZE = 52;

    /**
     * Creates a full 52-card deck, one card of every rank in every suit. The deck is not shuffled until reset() or
     * shuffle() is called.
     */
    public Deck() {
        super(FULL_DECK_SIZE);
        fill();
    }

    /**
     * Removes and returns the top card of the deck.
     *
     * @return the card that was dealt
     * @throws IllegalStateException if the deck is empty
     */
    public BlackjackCard dealCard() {
        if (isEmpty()) {
            throw new IllegalStateException("The deck is empty.");
        }
        return (BlackjackCard) removeTop();
    }

    /**
     * @return true if there are no cards left in the deck
     */
    public boolean isEmpty() {
        return getCards().isEmpty();
    }

    /**
     * Puts all 52 cards back in the deck and shuffles it. Used at the start of every round and when the deck runs out.
     */
    public void reset() {
        clear();
        fill();
        shuffle();
    }

    /**
     * Adds one card of every rank in every suit.
     */
    private void fill() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                add(new BlackjackCard(rank, suit));
            }
        }
    }
}
