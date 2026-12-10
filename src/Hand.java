/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * The cards held by one player or the dealer, and the Blackjack scoring rules for them.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class Hand extends GroupOfCards {

    /** The best possible total. Anything over this is a bust. */
    public static final int BLACKJACK_VALUE = 21;

    /**
     * The most cards a hand can ever need. A player can only hit while under 21 and every card is worth at least 1,
     * so a hand can never reach 22 cards.
     */
    public static final int MAX_CARDS = 21;

    private static final int ACE_ADJUSTMENT = 10;

    /**
     * Creates an empty hand.
     */
    public Hand() {
        super(MAX_CARDS);
    }

    /**
     * Adds a card to the hand.
     *
     * @param card the card to add
     * @throws IllegalArgumentException if the card is null
     * @throws IllegalStateException if the hand already has MAX_CARDS cards
     */
    public void addCard(BlackjackCard card) {
        add(card);
    }

    /**
     * Works out the hand's total. Each Ace counts as 11 unless that would put the hand over 21, in which case it
     * counts as 1.
     *
     * @return the best total for this hand, or 0 for an empty hand
     */
    public int getValue() {
        int total = 0;
        int aces = 0;
        for (Card card : getCards()) {
            BlackjackCard blackjackCard = (BlackjackCard) card;
            total += blackjackCard.getValue();
            if (blackjackCard.getRank() == Rank.ACE) {
                aces++;
            }
        }
        while (total > BLACKJACK_VALUE && aces > 0) {
            total -= ACE_ADJUSTMENT;
            aces--;
        }
        return total;
    }

    /**
     * @return true if the hand's total is over 21
     */
    public boolean isBust() {
        return getValue() > BLACKJACK_VALUE;
    }

    /**
     * @return true if the hand is exactly two cards that total 21 (an Ace and a 10-value card)
     */
    public boolean isBlackjack() {
        return getCards().size() == 2 && getValue() == BLACKJACK_VALUE;
    }

    /**
     * Removes every card from the hand so it can be used again next round.
     */
    @Override
    public void clear() {
        super.clear();
    }

    /**
     * @return the cards in the hand, for example "[Ace of Spades, King of Hearts]"
     */
    @Override
    public String toString() {
        return getCards().toString();
    }
}
