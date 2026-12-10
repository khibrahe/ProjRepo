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
 * Tests for BlackjackGame: Register Player, Declare Winner and full games of Play Game.
 *
 * @author Ibraheem Khan, December 2026
 */
public class BlackjackGameTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream console;
    private BlackjackGame game;
    private BlackjackPlayer sam;

    @Before
    public void setUp() {
        console = new ByteArrayOutputStream();
        System.setOut(new PrintStream(console));
        game = new BlackjackGame(new Scanner(""));
        game.registerPlayer("Sam");
        sam = (BlackjackPlayer) game.getPlayers().get(0);
    }

    @After
    public void restoreConsoleOutput() {
        System.setOut(originalOut);
    }

    /**
     * Adds one card of each given rank to a hand.
     *
     * @param hand the hand to add to
     * @param ranks the ranks to add
     */
    private void give(Hand hand, Rank... ranks) {
        for (Rank rank : ranks) {
            hand.addCard(new BlackjackCard(rank, Suit.CLUBS));
        }
    }

    /**
     * Plays a whole game where the keyboard input is the given text.
     *
     * @param typed everything typed during the game, one answer per line
     * @return everything the game printed
     */
    private String playGameTyping(String typed) {
        BlackjackGame scriptedGame = new BlackjackGame(new Scanner(typed));
        scriptedGame.play();
        return console.toString();
    }

    // ----- Register Player -----

    @Test
    public void testRegisterPlayerValidNameGood() {
        assertTrue(game.registerPlayer("Alex"));
    }

    @Test
    public void testRegisterPlayerTrimsSpacesGood() {
        game.registerPlayer("  Alex  ");
        assertEquals("Alex", game.getPlayers().get(1).getName());
    }

    @Test
    public void testRegisterPlayerBlankNameBad() {
        assertFalse(game.registerPlayer("   "));
    }

    @Test
    public void testRegisterPlayerNullNameBad() {
        assertFalse(game.registerPlayer(null));
    }

    @Test
    public void testRegisterPlayerDuplicateNameBad() {
        assertFalse(game.registerPlayer("Sam"));
    }

    @Test
    public void testRegisterPlayerDuplicateNameDifferentCaseBad() {
        assertFalse(game.registerPlayer("sAM"));
    }

    @Test
    public void testRegisterPlayerFourthPlayerBoundary() {
        game.registerPlayer("Alex");
        game.registerPlayer("Jordan");
        assertTrue(game.registerPlayer("Taylor"));
    }

    @Test
    public void testRegisterPlayerFifthPlayerBoundary() {
        game.registerPlayer("Alex");
        game.registerPlayer("Jordan");
        game.registerPlayer("Taylor");
        assertFalse(game.registerPlayer("Morgan"));
    }

    // ----- Declare Winner (getOutcome) -----

    @Test
    public void testGetOutcomePlayerHigherTotalWinsGood() {
        give(sam.getHand(), Rank.TEN, Rank.NINE);
        give(game.getDealer().getHand(), Rank.TEN, Rank.SEVEN);
        assertEquals(Outcome.WIN, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomeDealerHigherTotalLosesGood() {
        give(sam.getHand(), Rank.TEN, Rank.SEVEN);
        give(game.getDealer().getHand(), Rank.TEN, Rank.NINE);
        assertEquals(Outcome.LOSS, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomeEqualTotalsPushBoundary() {
        give(sam.getHand(), Rank.TEN, Rank.EIGHT);
        give(game.getDealer().getHand(), Rank.NINE, Rank.NINE);
        assertEquals(Outcome.PUSH, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomeDealerBustPlayerWinsGood() {
        give(sam.getHand(), Rank.TEN, Rank.TWO);
        give(game.getDealer().getHand(), Rank.TEN, Rank.SIX, Rank.KING);
        assertEquals(Outcome.WIN, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomePlayerBustLosesBad() {
        give(sam.getHand(), Rank.TEN, Rank.SIX, Rank.KING);
        give(game.getDealer().getHand(), Rank.TEN, Rank.SEVEN);
        assertEquals(Outcome.LOSS, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomePlayerAndDealerBothBustPlayerLosesBoundary() {
        give(sam.getHand(), Rank.TEN, Rank.SIX, Rank.KING);
        give(game.getDealer().getHand(), Rank.TEN, Rank.FIVE, Rank.QUEEN);
        assertEquals(Outcome.LOSS, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomePlayerBlackjackGood() {
        give(sam.getHand(), Rank.ACE, Rank.KING);
        give(game.getDealer().getHand(), Rank.TEN, Rank.NINE);
        assertEquals(Outcome.BLACKJACK, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomePlayerBlackjackBeatsDealerThreeCardTwentyOneBoundary() {
        give(sam.getHand(), Rank.ACE, Rank.QUEEN);
        give(game.getDealer().getHand(), Rank.SEVEN, Rank.SEVEN, Rank.SEVEN);
        assertEquals(Outcome.BLACKJACK, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomeDealerBlackjackBeatsPlayerThreeCardTwentyOneBoundary() {
        give(sam.getHand(), Rank.SEVEN, Rank.SEVEN, Rank.SEVEN);
        give(game.getDealer().getHand(), Rank.ACE, Rank.JACK);
        assertEquals(Outcome.LOSS, game.getOutcome(sam));
    }

    @Test
    public void testGetOutcomeBothBlackjackPushBoundary() {
        give(sam.getHand(), Rank.ACE, Rank.KING);
        give(game.getDealer().getHand(), Rank.ACE, Rank.TEN);
        assertEquals(Outcome.PUSH, game.getOutcome(sam));
    }

    @Test
    public void testDeclareWinnerShowsPlayerResultGood() {
        give(sam.getHand(), Rank.TEN, Rank.NINE);
        give(game.getDealer().getHand(), Rank.TEN, Rank.SEVEN);
        game.declareWinner();
        assertTrue(console.toString().contains("Sam (19) wins!"));
    }

    // ----- Play Game (full games with typed input) -----

    @Test
    public void testPlayOneRoundThenQuitGood() {
        String output = playGameTyping("Sam\nN\nS\nN\n");
        assertTrue(output.contains("Thanks for playing Blackjack!"));
    }

    @Test
    public void testPlayDealsTwoCardsToDealerGood() {
        BlackjackGame scriptedGame = new BlackjackGame(new Scanner("Sam\nN\nS\nN\n"));
        scriptedGame.play();
        assertTrue(scriptedGame.getDealer().getHand().getCards().size() >= 2);
    }

    @Test
    public void testPlayBlankNameIsRejectedBad() {
        String output = playGameTyping("\nSam\nN\nS\nN\n");
        assertTrue(output.contains("A name cannot be blank."));
    }

    @Test
    public void testPlayInvalidPlayAgainAnswerBad() {
        String output = playGameTyping("Sam\nN\nS\nmaybe\nN\n");
        assertTrue(output.contains("Please enter Y or N."));
    }

    @Test
    public void testPlayTableFullAfterFourPlayersBoundary() {
        String output = playGameTyping("A\nY\nB\nY\nC\nY\nD\nS\nS\nS\nS\nN\n");
        assertTrue(output.contains("The table is full (4 players)."));
    }

    @Test
    public void testPlayNoPlayersRegisteredBoundary() {
        String output = playGameTyping("");
        assertTrue(output.contains("At least one player must register to play."));
    }
}
