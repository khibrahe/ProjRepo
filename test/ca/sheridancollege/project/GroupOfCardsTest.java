/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Before;
import org.junit.Test;

/**
 * Tests for the fixes made to the starter GroupOfCards class.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class GroupOfCardsTest {

    private GroupOfCards group;

    @Before
    public void setUp() {
        group = new GroupOfCards(3);
    }

    @Test
    public void testGetCardsNewGroupNotNullGood() {
        assertNotNull(group.getCards());
    }

    @Test
    public void testGetCardsReturnsCopyGood() {
        group.add(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        group.getCards().clear();
        assertEquals(1, group.getCards().size());
    }

    @Test
    public void testShuffleKeepsEveryCardGood() {
        group.add(new BlackjackCard(Rank.ACE, Suit.HEARTS));
        group.add(new BlackjackCard(Rank.TWO, Suit.HEARTS));
        group.add(new BlackjackCard(Rank.THREE, Suit.HEARTS));
        group.shuffle();
        assertEquals(3, group.getCards().size());
    }

    @Test
    public void testShuffleEmptyGroupBoundary() {
        group.shuffle();
        assertEquals(0, group.getCards().size());
    }

    @Test(expected = IllegalStateException.class)
    public void testAddPastMaximumSizeBad() {
        for (int i = 0; i < 4; i++) {
            group.add(new BlackjackCard(Rank.TWO, Suit.CLUBS));
        }
    }

    @Test(expected = IllegalStateException.class)
    public void testRemoveTopFromEmptyGroupBad() {
        group.removeTop();
    }
}
