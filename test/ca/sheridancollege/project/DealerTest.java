/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for Dealer: the hit-below-17 house rule and the face-down card (Dealer Plays Turn use case).
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class DealerTest {

    private Dealer dealer;

    @Before
    public void setUp() {
        dealer = new Dealer();
    }

    /**
     * Adds one card of each given rank to the dealer's hand.
     *
     * @param ranks the ranks to add
     */
    private void give(Rank... ranks) {
        for (Rank rank : ranks) {
            dealer.getHand().addCard(new BlackjackCard(rank, Suit.HEARTS));
        }
    }

    @Test
    public void testWantsToHitOnTwelveGood() {
        give(Rank.TEN, Rank.TWO);
        assertTrue(dealer.wantsToHit());
    }

    @Test
    public void testWantsToHitOnSixteenBoundary() {
        give(Rank.TEN, Rank.SIX);
        assertTrue(dealer.wantsToHit());
    }

    @Test
    public void testWantsToHitOnSeventeenBoundary() {
        give(Rank.TEN, Rank.SEVEN);
        assertFalse(dealer.wantsToHit());
    }

    @Test
    public void testWantsToHitOnSoftSeventeenBoundary() {
        give(Rank.ACE, Rank.SIX);
        assertFalse(dealer.wantsToHit());
    }

    @Test
    public void testWantsToHitOnTwentyGood() {
        give(Rank.KING, Rank.QUEEN);
        assertFalse(dealer.wantsToHit());
    }

    @Test
    public void testGetUpCardIsFirstCardDealtGood() {
        give(Rank.NINE, Rank.KING);
        assertEquals(Rank.NINE, dealer.getUpCard().getRank());
    }

    @Test(expected = IllegalStateException.class)
    public void testGetUpCardWithNoCardsBad() {
        dealer.getUpCard();
    }

    @Test
    public void testNewDealerCardIsHiddenGood() {
        assertTrue(dealer.isCardHidden());
    }

    @Test
    public void testRevealHiddenCardGood() {
        dealer.revealHiddenCard();
        assertFalse(dealer.isCardHidden());
    }

    @Test
    public void testHideCardAfterRevealForNewRoundBoundary() {
        dealer.revealHiddenCard();
        dealer.hideCard();
        assertTrue(dealer.isCardHidden());
    }
}
