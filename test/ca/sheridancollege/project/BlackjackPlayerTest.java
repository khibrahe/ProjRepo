/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * Tests for BlackjackPlayer, mainly the hit/stand input used by the Hit and Stand use cases.
 *
 * @author Emmanuel Vasquez, December 2026
 */
public class BlackjackPlayerTest {

    private final PrintStream originalOut = System.out;

    @Before
    public void hideConsoleOutput() {
        System.setOut(new PrintStream(new ByteArrayOutputStream()));
    }

    @After
    public void restoreConsoleOutput() {
        System.setOut(originalOut);
    }

    /**
     * Creates a player whose answers come from the given text.
     *
     * @param typed what the player types, one answer per line
     * @return the player
     */
    private BlackjackPlayer playerTyping(String typed) {
        return new BlackjackPlayer("Sam", new Scanner(typed));
    }

    @Test
    public void testWantsToHitWhenPlayerEntersHGood() {
        assertTrue(playerTyping("H\n").wantsToHit());
    }

    @Test
    public void testWantsToHitWhenPlayerEntersSGood() {
        assertFalse(playerTyping("S\n").wantsToHit());
    }

    @Test
    public void testWantsToHitLowercaseWithSpacesBoundary() {
        assertTrue(playerTyping("  h  \n").wantsToHit());
    }

    @Test
    public void testWantsToHitInvalidInputThenStandBad() {
        assertFalse(playerTyping("X\nhit\nS\n").wantsToHit());
    }

    @Test
    public void testWantsToHitBlankInputThenHitBad() {
        assertTrue(playerTyping("\nH\n").wantsToHit());
    }

    @Test
    public void testWantsToHitNoInputLeftStandsBoundary() {
        assertFalse(playerTyping("").wantsToHit());
    }

    @Test
    public void testNewPlayerHasEmptyHandGood() {
        assertEquals(0, playerTyping("").getHand().getCards().size());
    }

    @Test
    public void testGetNameGood() {
        assertEquals("Sam", playerTyping("").getName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorBlankNameBad() {
        new BlackjackPlayer("   ", new Scanner(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testConstructorNullNameBad() {
        new BlackjackPlayer(null, new Scanner(""));
    }
}
