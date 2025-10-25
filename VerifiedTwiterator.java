//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Verified Twiterator Class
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
 * This class implements an Iterator that allows iteration over verified tweets in the linked list.
 * It takes a starting TweetNode and searches for the next verified tweet in the list. If none are
 * found, hasNext() returns false and the iterator stops.
 * 
 * @author blake
 *
 */
public class VerifiedTwiterator implements Iterator<Tweet> {
  private TweetNode next; // The next tweet node in the list


  /**
   * Constructs a VerifiedTwiterator starting from the specified TweetNode. Searches for the next
   * verified tweet in the linked list, and sets the next tweet as the starting point for iteration.
   * 
   * @param start the starting point for iteration
   */

  public VerifiedTwiterator(TweetNode start) {
    while (start != null && !start.getTweet().isUserVerified()) {
      start = start.getNext();
    }
    next = start;
  }

  /**
   * Returns true if there is at least one more verified tweet in the list, false otherwise.
   * 
   * @return true if there is at least one more verified tweet in the list, false otherwise.
   */

  @Override
  public boolean hasNext() {
    return next != null;
  }

  /**
   * Returns the next verified tweet in the list. If there are no more verified tweets, throws a
   * NoSuchElementException.
   * 
   * @return the next verified tweet in the list
   * @throws NoSuchElementException if there are no more verified tweets in the list
   */

  @Override
  public Tweet next() {
    //checks if the feed has a next node
    if (!hasNext()) {
      throw new NoSuchElementException();
    }
    TweetNode curr = next; // local variable to hold the next node
    next = next.getNext(); // gets the next node in feed
    // iterates through feed and checks if the user is verified
    while (next != null && !next.getTweet().isUserVerified()) {
      next = next.getNext();
    }
    return curr.getTweet();
  }
}
