/**
 * SYST 17796 Project - Blackjack.
 */
package ca.sheridancollege.project;

import java.util.Scanner;

/**
 * Runs a game of Blackjack for one to four players against the dealer. It handles registration, dealing, each
 * player's turn, the dealer's turn, the results, and asking whether to play another round.
 *
 * @author Ibraheem Khan, December 2026
 */
public class BlackjackGame extends Game {

    /** The most players allowed at the table, not counting the dealer. */
    private static final int MAX_PLAYERS = 4;

    private final Deck deck;
    private final Dealer dealer;
    private final Scanner input;

    /**
     * Creates a game with no players, a full deck and a dealer.
     *
     * @param input where all player input is read from (System.in during a real game)
     */
    public BlackjackGame(Scanner input) {
        super("Blackjack");
        this.input = input;
        this.deck = new Deck();
        this.dealer = new Dealer();
    }

    /**
     * @return the dealer for this game
     */
    public Dealer getDealer() {
        return dealer;
    }

    /**
     * @return the deck for this game
     */
    public Deck getDeck() {
        return deck;
    }

    /**
     * Adds a player to the table if the name is valid and there is room.
     *
     * @param name the player's name; leading and trailing spaces are removed
     * @return true if the player was added; false if the name is null, blank or already taken (ignoring case), or if
     * four players are already registered
     */
    public boolean registerPlayer(String name) {
        if (getPlayers().size() >= MAX_PLAYERS || name == null || name.trim().isEmpty()) {
            return false;
        }
        String trimmed = name.trim();
        if (isNameTaken(trimmed)) {
            return false;
        }
        getPlayers().add(new BlackjackPlayer(trimmed, input));
        return true;
    }

    /**
     * Plays the whole game: registers players if none are registered yet, then plays rounds until the players choose
     * to quit.
     */
    @Override
    public void play() {
        System.out.println("Welcome to " + getName() + "!");
        if (getPlayers().isEmpty()) {
            registerPlayers();
        }
        if (getPlayers().isEmpty()) {
            System.out.println("At least one player must register to play. Goodbye!");
            return;
        }
        boolean playing = true;
        while (playing) {
            playRound();
            playing = askPlayAgain();
        }
        System.out.println("Thanks for playing " + getName() + "!");
    }

    /**
     * Shows the result of the round for every player.
     */
    @Override
    public void declareWinner() {
        System.out.println();
        System.out.println("--- Results ---");
        for (Player player : getPlayers()) {
            BlackjackPlayer blackjackPlayer = (BlackjackPlayer) player;
            System.out.println(blackjackPlayer.getName() + " (" + blackjackPlayer.getHand().getValue() + ") "
                    + getOutcome(blackjackPlayer).getMessage());
        }
    }

    /**
     * Compares one player's hand with the dealer's hand using the Blackjack rules.
     *
     * @param player the player to check
     * @return the player's result for this round
     */
    public Outcome getOutcome(BlackjackPlayer player) {
        Hand playerHand = player.getHand();
        Hand dealerHand = dealer.getHand();
        if (playerHand.isBust()) {
            return Outcome.LOSS;
        }
        if (playerHand.isBlackjack() && dealerHand.isBlackjack()) {
            return Outcome.PUSH;
        }
        if (playerHand.isBlackjack()) {
            return Outcome.BLACKJACK;
        }
        if (dealerHand.isBlackjack() || dealerHand.getValue() > playerHand.getValue() && !dealerHand.isBust()) {
            return Outcome.LOSS;
        }
        if (dealerHand.isBust() || playerHand.getValue() > dealerHand.getValue()) {
            return Outcome.WIN;
        }
        return Outcome.PUSH;
    }

    /**
     * Asks for player names until the table is full or the players choose to start.
     */
    private void registerPlayers() {
        while (getPlayers().size() < MAX_PLAYERS) {
            System.out.print("Enter player " + (getPlayers().size() + 1) + "'s name: ");
            if (!input.hasNextLine()) {
                System.out.println();
                return;
            }
            String name = input.nextLine();
            if (!registerPlayer(name)) {
                if (name.trim().isEmpty()) {
                    System.out.println("A name cannot be blank. Please try again.");
                } else {
                    System.out.println("That name is already taken. Please try another one.");
                }
                continue;
            }
            System.out.println(name.trim() + " has joined the table.");
            if (getPlayers().size() < MAX_PLAYERS && !askYesNo("Add another player? (Y/N): ")) {
                return;
            }
        }
        System.out.println("The table is full (" + MAX_PLAYERS + " players).");
    }

    /**
     * Plays one full round: deal, every player's turn, the dealer's turn and the results.
     */
    private void playRound() {
        deck.reset();
        dealer.getHand().clear();
        dealer.hideCard();
        for (Player player : getPlayers()) {
            ((BlackjackPlayer) player).getHand().clear();
        }
        dealInitialCards();
        for (Player player : getPlayers()) {
            playerTurn((BlackjackPlayer) player);
        }
        dealerTurn();
        declareWinner();
    }

    /**
     * Deals two cards to every player and the dealer, one at a time. The dealer's second card is face down.
     */
    private void dealInitialCards() {
        for (int round = 0; round < 2; round++) {
            for (Player player : getPlayers()) {
                dealTo((BlackjackPlayer) player);
            }
            dealTo(dealer);
        }
        System.out.println();
        System.out.println("Dealer shows: " + dealer.getUpCard() + " and one face-down card");
        for (Player player : getPlayers()) {
            showStatus((BlackjackPlayer) player);
        }
    }

    /**
     * Lets one player hit until they stand, bust or reach 21. A player dealt a Blackjack skips their turn.
     *
     * @param p the player whose turn it is
     */
    private void playerTurn(BlackjackPlayer p) {
        p.play();
        showStatus(p);
        if (p.getHand().isBlackjack()) {
            System.out.println("Blackjack! " + p.getName() + " skips this turn.");
            return;
        }
        while (p.getHand().getValue() < Hand.BLACKJACK_VALUE) {
            if (!p.wantsToHit()) {
                System.out.println(p.getName() + " stands on " + p.getHand().getValue() + ".");
                return;
            }
            dealTo(p);
            showStatus(p);
        }
        if (p.getHand().isBust()) {
            System.out.println("Bust! " + p.getName() + " is over 21.");
        } else {
            System.out.println(p.getName() + " has 21!");
        }
    }

    /**
     * Reveals the dealer's face-down card, then hits until the dealer reaches 17 or more. If every player has busted,
     * the dealer does not draw.
     */
    private void dealerTurn() {
        dealer.play();
        dealer.revealHiddenCard();
        showStatus(dealer);
        if (allPlayersBust()) {
            System.out.println("Every player busted, so the dealer does not draw.");
            return;
        }
        while (dealer.wantsToHit()) {
            dealTo(dealer);
            showStatus(dealer);
        }
        if (dealer.getHand().isBust()) {
            System.out.println("Dealer busts!");
        } else {
            System.out.println("Dealer stands on " + dealer.getHand().getValue() + ".");
        }
    }

    /**
     * Prints a player's cards and total.
     *
     * @param p the player to show
     */
    private void showStatus(BlackjackPlayer p) {
        System.out.println(p.getName() + ": " + p.getHand() + " = " + p.getHand().getValue());
    }

    /**
     * @return true if the players want to play another round
     */
    private boolean askPlayAgain() {
        return askYesNo("Play another round? (Y/N): ");
    }

    /**
     * Checks whether a name is already used by a registered player, ignoring case.
     *
     * @param name the name to check
     * @return true if another player already has this name
     */
    private boolean isNameTaken(String name) {
        for (Player player : getPlayers()) {
            if (player.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Deals the top card of the deck to a player. If the deck is empty, a new shuffled deck is used.
     *
     * @param p the player or dealer receiving the card
     */
    private void dealTo(BlackjackPlayer p) {
        if (deck.isEmpty()) {
            System.out.println("The deck is empty, so a new shuffled deck is being used.");
            deck.reset();
        }
        p.getHand().addCard(deck.dealCard());
    }

    /**
     * @return true if every player's hand is over 21
     */
    private boolean allPlayersBust() {
        for (Player player : getPlayers()) {
            if (!((BlackjackPlayer) player).getHand().isBust()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Asks a yes/no question until the answer is Y or N, in upper or lower case. No more input counts as no.
     *
     * @param question the question to show
     * @return true for Y, false for N
     */
    private boolean askYesNo(String question) {
        while (true) {
            System.out.print(question);
            if (!input.hasNextLine()) {
                System.out.println();
                return false;
            }
            String answer = input.nextLine().trim().toUpperCase();
            if (answer.equals("Y")) {
                return true;
            }
            if (answer.equals("N")) {
                return false;
            }
            System.out.println("Please enter Y or N.");
        }
    }
}
