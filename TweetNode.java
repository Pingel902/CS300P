//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Node Creation Class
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
/**
 * A class representing a node in a linked list of tweets.
 * 
 * @author blake
 *
 */
public class TweetNode {
  private TweetNode nextTweet; // The next tweet node in the list.
  private Tweet tweet; // The tweet object held by this node.

  /**
   * Constructs a new tweet node with the given tweet and next node.
   * 
   * @param tweet the tweet object to hold in the node.
   * @param next  the next tweet node in the list.
   */
  public TweetNode(Tweet tweet, TweetNode next) {
    this.tweet = tweet;
    this.nextTweet = next;
  }

  /**
   * Constructs a new tweet node with the given tweet and no next node.
   * 
   * @param tweet the tweet object to hold in the node.
   */
  public TweetNode(Tweet tweet) {
    this(tweet, null);
  }

  /**
   * Returns the tweet object held by this node.
   * 
   * @return the tweet object held by this node.
   */

  public Tweet getTweet() {
    return this.tweet;
  }

  /**
   * Returns the next tweet node in the list.
   * 
   * @return the next tweet node in the list.
   */
  public TweetNode getNext() {
    return nextTweet;
  }

  /**
   * Sets the next tweet node in the list.
   * 
   * @param next the next tweet node in the list to set.
   */
  public void setNext(TweetNode next) {
    this.nextTweet = next;
  }

}
