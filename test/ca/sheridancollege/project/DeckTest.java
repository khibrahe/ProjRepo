/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for Deck: building, dealing, running out and resetting.
 *
 * @author Ibraheem Khan, December 2026
 */
public class DeckTest {

    private Deck deck;

    @Before
    public void setUp() {
        deck = new Deck();
    }

    @Test
    public void testNewDeckHas52CardsGood() {
        assertEquals(52, deck.getCards().size());
    }

    @Test
    public void testNewDeckHasNoDuplicateCardsGood() {
        Set<String> unique = new HashSet<>();
        for (Card card : deck.getCards()) {
            unique.add(card.toString());
        }
        assertEquals(52, unique.size());
    }

    @Test
    public void testNewDeckIsNotEmptyGood() {
        assertFalse(deck.isEmpty());
    }

    @Test
    public void testDealCardRemovesOneCardGood() {
        deck.dealCard();
        assertEquals(51, deck.getCards().size());
    }

    @Test
    public void testDealLastCardLeavesDeckEmptyBoundary() {
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        assertTrue(deck.isEmpty());
    }

    @Test(expected = IllegalStateException.class)
    public void testDealCardFromEmptyDeckBad() {
        for (int i = 0; i < 53; i++) {
            deck.dealCard();
        }
    }

    @Test
    public void testResetRefillsEmptyDeckGood() {
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }
        deck.reset();
        assertEquals(52, deck.getCards().size());
    }

    @Test
    public void testResetAfterPartialDealBoundary() {
        deck.dealCard();
        deck.reset();
        assertEquals(52, deck.getCards().size());
    }
}
