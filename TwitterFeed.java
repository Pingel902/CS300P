//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Twitter Feed using ListADT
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
 * This class implements the ListADT and Iterable interfaces to create a TwitterFeed object. It
 * allows the user to add and delete tweets, get the head and tail tweets, and iterate through the
 * tweets in various modes. It also implements basic methods such as size, isEmpty, contains, and
 * indexOf.
 * 
 * @author blake
 *
 */

public class TwitterFeed implements ListADT<Tweet>, Iterable<Tweet> {
  private TweetNode head; // the tweetNode at the start of the list
  private TweetNode tail; // the tweetNode at the end of the list
  private int size; // the number of tweetNodes within the list
  private TimelineMode mode; // Enum of way to iterate through the list
  private static double ratio; // the ratio between likes and retweets

  /**
   * Constructor for TwitterFeed. Initializes the head and tail to null, and size to 0. Sets the
   * timeline mode to chronological and ratio to 0.5.
   */

  public TwitterFeed() {
    head = null;
    tail = null;
    size = 0;
    mode = TimelineMode.CHRONOLOGICAL;
    ratio = 0.5;
  }

  /**
   * Returns the number of tweetNodes in the list.
   * 
   * @return the size of the list
   */
  @Override
  public int size() {
    return size;
  }

  /**
   * Checks whether the list is empty or not.
   * 
   * @return true if the list is empty, false otherwise
   */

  @Override
  public boolean isEmpty() {
    if (size == 0 && head == null && tail == null) {
      return true;
    }
    return false;
  }

  /**
   * Returns true if the specified Tweet object is in the list.
   * 
   * @param findObject the Tweet object to search for
   * @return true if the specified Tweet object is in the list, false otherwise
   */

  @Override
  public boolean contains(Tweet findObject) {

    // Sets the head and then loops through the twitter feed looking for an object that equals the
    // object given in the paramter and if it does it returns it

    TweetNode tmp = this.head;
    for (int i = 0; i < size; i++) {
      if (tmp.getTweet().equals(findObject)) {
        return true;
      }
      tmp = tmp.getNext();
    }
    return false;
  }

  /**
   * Returns the index of the first occurrence of the specified Tweet object in the list.
   * 
   * @param findObject the Tweet object to search for
   * @return the index of the first occurrence of the specified Tweet object, or -1 if the object is
   *         not found
   */
  @Override
  public int indexOf(Tweet findObject) {

    // Iterates through the twitter feed looking for what index the objects are equal to each other
    TweetNode tmp = this.head;
    for (int i = 0; i < size; i++) {
      if (tmp.equals(findObject)) {
        return i;
      }
      tmp = tmp.getNext();
    }

    return -1;

  }

  /**
   * Returns the Tweet object at the specified index in the list.
   * 
   * @param index the index of the Tweet object to get
   * @return the Tweet object at the specified index
   * @throws IndexOutOfBoundsException if the index is out of bounds of the list
   */

  @Override
  public Tweet get(int index) throws IndexOutOfBoundsException {
    // checks to make sure index is valid
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Invalid Index");
    }
    // iterates through twitter feed until it has reached the index and returns that value
    TweetNode tmp = this.head;
    for (int i = 0; i < index; i++) {
      tmp = tmp.getNext();
    }
    return tmp.getTweet();


  }

  /**
   * Returns the head tweet from the list
   * 
   * @return Tweet the first tweet in the list
   * @throws NoSuchElementException if the list is empty
   */

  public Tweet getHead() throws NoSuchElementException {
    if (size == 0) {
      throw new NoSuchElementException("No tweets");
    }
    return head.getTweet();
  }

  /**
   * Returns the tail tweet from the list
   * 
   * @return Tweet the last tweet in the list
   * @throws NoSuchElementException if the list is empty
   */

  public Tweet getTail() throws NoSuchElementException {
    if (size == 0) {
      throw new NoSuchElementException("No tweets");
    }
    return tail.getTweet();
  }

  /**
   * Adds the specified element to the end of this list.
   * 
   * @param newObject the tweet to add to the list
   */

  @Override
  public void addLast(Tweet newObject) {
    // TODO Auto-generated method stub
    TweetNode newNode = new TweetNode(newObject);
    if (size == 0) {
      head = newNode;
      tail = newNode;
    } else {
      tail.setNext(newNode);
      tail = newNode;
    }
    size++;
  }

  /**
   * Adds the specified element to the beginning of this list.
   * 
   * @param newObject the tweet to add to the list
   */

  @Override
  public void addFirst(Tweet newObject) {
    // creates a new node and sets the head to that new node and set the tail to that new node
    // Only implements if it is an empty feed

    TweetNode newNode = new TweetNode(newObject, head);
    if (size == 0) {
      head = newNode;
      tail = newNode;


    } else { // IF it is not empty it connect the new node to the next and moves the head to new the
             // node
      newNode.setNext(head);
      head = newNode;
    }
    size++;

  }

  /**
   * nserts the specified element at the specified position in this list.
   * 
   * @param index     the index at which the specified tweet is to be inserted
   * @param newObject the tweet to be inserted
   * @throws IndexOutOfBoundsException if the index is out of range
   */
  @Override
  public void add(int index, Tweet newObject) throws IndexOutOfBoundsException {

    if (index < 0 || index > size) {
      throw new IndexOutOfBoundsException("Invalid index to add at");
    }



    TweetNode newNode = new TweetNode(newObject);
    if (index == 0) {
      addFirst(newObject);
    } else if (index == size) {
      addLast(newObject);
    } else {

      // Sets the a runner to iterate through until the given index and connects the new node
      TweetNode runner = head;
      for (int i = 0; i < index - 1; i++) {
        runner = runner.getNext();
      }
      newNode.setNext(runner.getNext());
      runner.setNext(newNode);
      size++;
    }



  }

  /**
   * Removes the element at the specified position in this list.
   * 
   * @param index the index of the element to be removed
   * @return Tweet the tweet that was removed from the list
   * @throws IndexOutOfBoundsException if the index is out of range
   */

  @Override
  public Tweet delete(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Invalid index");
    }
    Tweet deletedTweet = null;
    if (index == 0) {
      deletedTweet = head.getTweet();
      head = head.getNext();
      if (head == null) {
        tail = null;
      }
    } else if (index == size - 1) {

      // iterates through feed until the end and adds in the node and rearranges the
      // connections for that node
      TweetNode runner = head;
      for (int i = 0; i < index - 1; i++) {
        runner = runner.getNext();
      }
      deletedTweet = tail.getTweet();
      tail = runner;
      tail.setNext(null);
    } else {
      // iterates through feed until the given index and add in the node and rearranges the
      // connections for that node
      TweetNode prev = head;
      for (int i = 0; i < index - 1; i++) {
        prev = prev.getNext();
      }
      TweetNode current = prev.getNext();
      deletedTweet = current.getTweet();
      prev.setNext(current.getNext());
      current.setNext(null);
    }
    size--;
    return deletedTweet;
  }

  /**
   * Sets the timeline mode of the TwitterFeed object.
   * 
   * @param m The mode to set the TwitterFeed to.
   */

  public void setMode(TimelineMode m) {
    this.mode = m;
  }

  /**
   * Returns an iterator that can be used to iterate through the tweets in the TwitterFeed object.
   * The iterator returned will depend on the timeline mode set for the TwitterFeed object.
   * 
   * @return Iterator<Tweet> An iterator for iterating through the tweets in the TwitterFeed object.
   */

  public Iterator<Tweet> iterator() {
    if (mode == TimelineMode.CHRONOLOGICAL) {
      return new ChronoTwiterator(head);
    } else if (mode == TimelineMode.VERIFIED_ONLY) {
      return new VerifiedTwiterator(head);
    } else if (mode == TimelineMode.LIKE_RATIO) {
      return new RatioTwiterator(head, ratio);
    } else {
      return null;
    }
  }
}


