//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Ratio Twiterator Class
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
 * This class implements the Iterator interface to create a RatioTwiterator object. It allows the
 * user to iterate through the tweets in the TwitterFeed object with a likes ratio greater than or
 * equal to a specified threshold. The threshold value is specified in the constructor.
 * 
 * @author blake
 *
 */

public class RatioTwiterator implements Iterator<Tweet> {
  private final double THRESHOLD; // the minimum likes ratio threshold
  private TweetNode next; // the next tweet to be returned by the iterator

  /**
   * Constructor for RatioTwiterator. Initializes the threshold to the specified value and finds the
   * next tweet with a likes ratio greater than or equal to the threshold.
   * 
   * @param startNode the starting TweetNode in the TwitterFeed object
   * @param threshold threshold the minimum likes ratio threshold
   */

  public RatioTwiterator(TweetNode startNode, double threshold) {
    this.THRESHOLD = threshold;

    // Find the next tweet with a likes ratio >= threshold
    while (startNode != null && startNode.getTweet().getLikesRatio() < threshold) {
      startNode = startNode.getNext();
    }

    this.next = startNode;
  }

  /**
   * Returns true if there is a next tweet to be returned by the iterator.
   * 
   * @return true if there is a next tweet to be returned, false otherwise
   */

  public boolean hasNext() {
    return next != null;
  }

  /**
   * Returns the next tweet in the TwitterFeed object with a likes ratio greater than or equal to
   * the threshold.
   * 
   * @return the next tweet in the TwitterFeed object with a likes ratio greater than or equal to
   *         the threshold
   * @throws NoSuchElementException if there are no more tweets to iterate over
   */

  public Tweet next() throws NoSuchElementException {
    if (!hasNext()) {
      throw new NoSuchElementException("No more tweets to iterate over");
    }

    Tweet currentTweet = next.getTweet(); //holds the current tweet
    // Iterates trough feed return only those who are less than threshold ratio
    do {
      next = next.getNext();
    } while (next != null && next.getTweet().getLikesRatio() < THRESHOLD);

    return currentTweet;
  }
}
