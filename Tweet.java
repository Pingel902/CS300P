//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Tweet Creation Class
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

import java.util.Calendar;
import java.util.Date;

/**
 * A Tweet class representing a tweet with various properties such as user, text, number of likes
 * and retweets, and timestamp. Throws exceptions for invalid user or text, if the text is too long,
 * or if dateGenerator has not been set.
 * 
 * @author blake
 *
 */

public class Tweet {
  private static Calendar dateGenerator ; // static reference to the Calendar class
  private User user; // the user who posted the tweet
  private String text; // the text of the tweet
  private int numLikes; // the number of likes of the tweet
  private int numRetweets; // the number of retweets of the tweet
  private Date timestamp; // the timestamp of the tweet
  private static final int MAX_LENGTH = 280; //// maximum length of the tweet

  /**
   * Constructor for creating a tweet object.
   * 
   * @param user the user who posted the tweet.
   * @param text the text of the tweet.
   * @throws IllegalArgumentException if the text length exceeds MAX_LENGTH.
   * @throws NullPointerException     if either user or text is null.
   * @throws IllegalStateException    if dateGenerator has not been set.
   */
  public Tweet(User user, String text){
    
    if (user == null || text == null) {
      throw new NullPointerException("No Valid user or no valid text");
    }
    if (text.length() > MAX_LENGTH) {
      throw new IllegalArgumentException("To many characters in tweet");
    }

    if (dateGenerator == null) {
      throw new IllegalStateException("Data has not been generated yet");
    }

    this.user = user;
    this.text = text;
    this.numLikes = 0;
    this.numRetweets = 0;
    this.timestamp = dateGenerator.getTime();
  }

  /**
   * Sets the static dateGenerator field of the class to the provided Calendar object.
   * 
   * @param c c the Calendar object to be set as the dateGenerator.
   */

  public static void setCalendar(Calendar c) {
    Tweet.dateGenerator = c;
  }

  /**
   * Returns the text of the tweet.
   * 
   * @return the text of the tweet
   */

  public String getText() {
    return text;
  }

  /**
   * Returns the total engagement (likes + retweets) of the tweet.
   * 
   * @return the total engagement of the tweet.
   */

  public int getTotalEngagement() {
    return numLikes + numRetweets;
  }

  /**
   * Returns a boolean value indicating whether the user who posted the tweet is verified or not.
   * 
   * @return true if the user who posted the tweet is verified, false otherwise.
   */

  public boolean isUserVerified() {
    return this.user.isVerified();
  }

  /**
   * Returns the likes ratio of the tweet.
   * 
   * @return the likes ratio of the tweet.
   */

  public double getLikesRatio() {
    if (numLikes == 0 && numRetweets == 0) {
      return -1;
    } else {
      return numLikes / (numLikes + numRetweets);
    }
  }

  /**
   * Increases the number of likes of the tweet by 1.
   */


  public void like() {
    this.numLikes += 1;
  }

  /**
   * Increases the number of retweets of the tweet by 1.
   */
  public void retweet() {
    this.numRetweets += 1;
  }

  /**
   * Overrides the equals method of the Object class to compare the text, user, and timestamp
   * properties of two Tweet objects.
   * 
   * @param o The object to compare to.
   * @return boolean true if the object is equal to the tweet, false otherwise.
   */

  @Override
  public boolean equals(Object o) {
    //converts o into the type Tweet
    Tweet otherTweet = (Tweet) o;
    if (this.text.equals(otherTweet.text) && this.user.toString().equals(otherTweet.user.toString())
        && this.timestamp.equals(otherTweet.timestamp)) {
      return true;
    } else {
      return false;
    }
  }

  /**
   * Overrides the toString method of the Object class to provide a string representation of the
   * tweet object.
   * 
   * @return A string representation of the tweet object.
   */

  @Override
  public String toString() {

    return "tweet from " + user.toString() + " at " + timestamp.toString() + ":\n-- " + text
        + "\n-- " + "likes: " + numLikes + "\n-- retweets: " + numRetweets;

  }


}
