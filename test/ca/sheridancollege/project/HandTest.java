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
 * Tests for Hand: scoring (including the Ace rule), bust, Blackjack, adding and clearing cards.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class HandTest {

    private Hand hand;

    @Before
    public void setUp() {
        hand = new Hand();
    }

    /**
     * Adds one card of each given rank to the hand.
     *
     * @param ranks the ranks to add
     */
    private void give(Rank... ranks) {
        for (Rank rank : ranks) {
            hand.addCard(new BlackjackCard(rank, Suit.SPADES));
        }
    }

    @Test
    public void testGetValueEmptyHandIsZeroBoundary() {
        assertEquals(0, hand.getValue());
    }

    @Test
    public void testGetValueNumberCardsGood() {
        give(Rank.FIVE, Rank.NINE);
        assertEquals(14, hand.getValue());
    }

    @Test
    public void testGetValueFaceCardsGood() {
        give(Rank.JACK, Rank.QUEEN);
        assertEquals(20, hand.getValue());
    }

    @Test
    public void testGetValueAceCountsAsElevenGood() {
        give(Rank.ACE, Rank.SIX);
        assertEquals(17, hand.getValue());
    }

    @Test
    public void testGetValueAceCountsAsOneWhenElevenWouldBustGood() {
        give(Rank.ACE, Rank.NINE, Rank.FIVE);
        assertEquals(15, hand.getValue());
    }

    @Test
    public void testGetValueTwoAcesBoundary() {
        give(Rank.ACE, Rank.ACE);
        assertEquals(12, hand.getValue());
    }

    @Test
    public void testGetValueFourAcesBoundary() {
        give(Rank.ACE, Rank.ACE, Rank.ACE, Rank.ACE);
        assertEquals(14, hand.getValue());
    }

    @Test
    public void testGetValueExactlyTwentyOneBoundary() {
        give(Rank.TEN, Rank.FIVE, Rank.SIX);
        assertEquals(21, hand.getValue());
    }

    @Test
    public void testIsBustOverTwentyOneGood() {
        give(Rank.KING, Rank.QUEEN, Rank.TWO);
        assertTrue(hand.isBust());
    }

    @Test
    public void testIsBustAtTwentyOneBoundary() {
        give(Rank.KING, Rank.FIVE, Rank.SIX);
        assertFalse(hand.isBust());
    }

    @Test
    public void testIsBustSoftHandNotBustBoundary() {
        give(Rank.ACE, Rank.KING, Rank.QUEEN);
        assertFalse(hand.isBust());
    }

    @Test
    public void testIsBlackjackAceAndKingGood() {
        give(Rank.ACE, Rank.KING);
        assertTrue(hand.isBlackjack());
    }

    @Test
    public void testIsBlackjackThreeCardTwentyOneBad() {
        give(Rank.SEVEN, Rank.SEVEN, Rank.SEVEN);
        assertFalse(hand.isBlackjack());
    }

    @Test
    public void testIsBlackjackTwoCardsNotTwentyOneBad() {
        give(Rank.ACE, Rank.NINE);
        assertFalse(hand.isBlackjack());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testAddCardNullBad() {
        hand.addCard(null);
    }

    @Test
    public void testAddCardUpToMaxCardsBoundary() {
        for (int i = 0; i < Hand.MAX_CARDS; i++) {
            give(Rank.TWO);
        }
        assertEquals(Hand.MAX_CARDS, hand.getCards().size());
    }

    @Test(expected = IllegalStateException.class)
    public void testAddCardBeyondMaxCardsBad() {
        for (int i = 0; i <= Hand.MAX_CARDS; i++) {
            give(Rank.TWO);
        }
    }

    @Test
    public void testClearEmptiesHandGood() {
        give(Rank.ACE, Rank.KING);
        hand.clear();
        assertEquals(0, hand.getCards().size());
    }
}
