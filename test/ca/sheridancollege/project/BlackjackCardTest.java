/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for BlackjackCard and the card values stored in Rank.
 *
 * @author Ibraheem Khan, December 2026
 */
public class BlackjackCardTest {

    @Test
    public void testGetValueNumberCardGood() {
        BlackjackCard card = new BlackjackCard(Rank.SEVEN, Suit.HEARTS);
        assertEquals(7, card.getValue());
    }

    @Test
    public void testGetValueFaceCardGood() {
        BlackjackCard card = new BlackjackCard(Rank.KING, Suit.CLUBS);
        assertEquals(10, card.getValue());
    }

    @Test
    public void testGetValueAceIsElevenBoundary() {
        BlackjackCard card = new BlackjackCard(Rank.ACE, Suit.SPADES);
        assertEquals(11, card.getValue());
    }

    @Test
    public void testGetValueTwoIsLowestBoundary() {
        BlackjackCard card = new BlackjackCard(Rank.TWO, Suit.DIAMONDS);
        assertEquals(2, card.getValue());
    }

    @Test
    public void testToStringShowsRankAndSuitGood() {
        BlackjackCard card = new BlackjackCard(Rank.QUEEN, Suit.HEARTS);
        assertEquals("Queen of Hearts", card.toString());
    }

    @Test
    public void testGetRankGood() {
        BlackjackCard card = new BlackjackCard(Rank.TEN, Suit.CLUBS);
        assertEquals(Rank.TEN, card.getRank());
    }

    @Test
    public void testGetSuitGood() {
        BlackjackCard card = new BlackjackCard(Rank.TEN, Suit.CLUBS);
        assertEquals(Suit.CLUBS, card.getSuit());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorNullRankBad() {
        new BlackjackCard(null, Suit.HEARTS);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorNullSuitBad() {
        new BlackjackCard(Rank.ACE, null);
    }
}
