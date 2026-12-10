/**
 * SYST 17796 Project Base code.
 * Students can modify and extend to implement their game.
 * Add your name as an author and the date!
 */
package ca.sheridancollege.project;

import java.util.ArrayList;
import java.util.Collections;

/**
 * A concrete class that represents any grouping of cards for a Game. HINT, you might want to subclass this more than
 * once. The group of cards has a maximum size attribute which is flexible for reuse.
 *
 * <p>Modified for Blackjack: the card list is now created in the constructor so it is never null, getCards() returns
 * a copy so other classes cannot change the group directly, and subclasses (Deck and Hand) change the group through the
 * protected add, removeTop and clear methods, which respect the maximum size.</p>
 *
 * @author khibrahe
 * @author Paul Bonenfant Jan 2020
 * @author Emmanuel Vasquez, December 2026 (modified)
 */
public class GroupOfCards {

    //The group of cards, stored in an ArrayList
    private ArrayList<Card> cards;
    private int size;//the size of the grouping

    /**
     * Creates an empty group of cards that can hold up to the given number of cards.
     *
     * @param size the maximum number of cards in this group
     */
    public GroupOfCards(int size) {
        this.size = size;
        this.cards = new ArrayList<>();
    }

    /**
     * A method that will get the group of cards as an ArrayList. A copy is returned so that changing the returned
     * list does not change this group.
     *
     * @return a copy of the group of cards.
     */
    public ArrayList<Card> getCards() {
        return new ArrayList<>(cards);
    }

    /**
     * Shuffles the cards in this group into a random order.
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * @return the size of the group of cards
     */
    public int getSize() {
        return size;
    }

    /**
     * @param size the max size for the group of cards
     */
    public void setSize(int size) {
        this.size = size;
    }

    /**
     * Adds a card to the top of this group.
     *
     * @param card the card to add
     * @throws IllegalArgumentException if the card is null
     * @throws IllegalStateException if the group already holds its maximum number of cards
     */
    protected final void add(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("A card cannot be null.");
        }
        if (cards.size() >= size) {
            throw new IllegalStateException("This group cannot hold more than " + size + " cards.");
        }
        cards.add(card);
    }

    /**
     * Removes and returns the card on top of this group.
     *
     * @return the top card
     * @throws IllegalStateException if the group is empty
     */
    protected final Card removeTop() {
        if (cards.isEmpty()) {
            throw new IllegalStateException("There are no cards to remove.");
        }
        return cards.remove(cards.size() - 1);
    }

    /**
     * Removes every card from this group.
     */
    protected void clear() {
        cards.clear();
    }

}//end class
