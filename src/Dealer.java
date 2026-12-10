/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

/**
 * The computer-controlled dealer. The dealer never makes a choice: it hits on 16 or less and stands on 17 or more,
 * including a soft 17. Its second card stays face down until revealHiddenCard() is called.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class Dealer extends BlackjackPlayer {

    /** The dealer stands once its total reaches this value. */
    private static final int STAND_VALUE = 17;

    private boolean cardHidden;

    /**
     * Creates the dealer with an empty hand and its second card hidden.
     */
    public Dealer() {
        super("Dealer", null);
        cardHidden = true;
    }

    /**
     * Applies the house rule instead of asking anyone.
     *
     * @return true if the dealer's total is under 17
     */
    @Override
    public boolean wantsToHit() {
        return getHand().getValue() < STAND_VALUE;
    }

    /**
     * Gets the dealer's face-up card, which is the first card dealt to the dealer.
     *
     * @return the face-up card
     * @throws IllegalStateException if the dealer has no cards
     */
    public BlackjackCard getUpCard() {
        if (getHand().getCards().isEmpty()) {
            throw new IllegalStateException("The dealer has no cards yet.");
        }
        return (BlackjackCard) getHand().getCards().get(0);
    }

    /**
     * Turns the dealer's face-down card face up.
     */
    public void revealHiddenCard() {
        cardHidden = false;
    }

    /**
     * @return true while the dealer's second card is face down
     */
    public boolean isCardHidden() {
        return cardHidden;
    }

    /**
     * Turns the dealer's second card face down again for a new round.
     */
    public void hideCard() {
        cardHidden = true;
    }
}
