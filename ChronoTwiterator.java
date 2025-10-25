//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Chronological Order Twiterator Class
// Course: CS 300 Spring 2023
//
// Author: Blake Pingel
// Email: bepingel@wisc.edu
// Lecturer: Mouna Kacem
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: none
// Partner Email: none
// Partner Lecturer's Name: none
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
// _X__ Write-up states that pair programming is allowed for this assignment.
// __X_ We have both read and understand the course Pair Programming Policy.
// _X__ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons: none
// Online Sources: none
//
///////////////////////////////////////////////////////////////////////////////
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * This class implements the Iterator interface to create a chronological iterator for the
 * TwitterFeed class. It allows iterating through the tweets in chronological order.
 * 
 * @author blake
 *
 */

public class ChronoTwiterator implements Iterator<Tweet> {
  private TweetNode next;

  /**
   * Constructor for ChronoTwiterator. Initializes the next TweetNode to startNode.
   * 
   * @param startNode the starting TweetNode for the iterator.
   */

  public ChronoTwiterator(TweetNode startNode) {
    this.next = startNode;
  }

  /**
   * Checks if there is a next tweet in the iteration.
   * 
   * @return true if there is a next tweet, false otherwise.
   */

  public boolean hasNext() {
    return next != null;
  }

  /**
   * Returns the next Tweet in the iteration.
   * 
   * @return the next Tweet in the iteration
   * @throws NoSuchElementException if there are no more Tweets to iterate over
   */
  @Override
  public Tweet next() throws NoSuchElementException {
    //checks to make sure feed has a next node
    if (!hasNext()) {
      throw new NoSuchElementException("No more tweets to iterate over");
    }
    Tweet currentTweet = next.getTweet(); // holds the next node
    next = next.getNext();
    return currentTweet;
  }

}
