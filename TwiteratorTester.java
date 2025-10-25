//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Tweet List Tester Class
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
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A class containing a series of tests for the TweetNode, TwitterFeed, Tweet, and User classes.
 * 
 * @author blake
 *
 */

public class TwiteratorTester {
  /**
   * Tests the TweetNode class.
   * 
   * @return true if all tests pass, false otherwise.
   */
  public static boolean testNode() {
    try {



      // Initialize dateGenerator

      Calendar test = Calendar.getInstance();
      test.set(2012, Calendar.MAY, 22, 14, 46, 03);
      Tweet.setCalendar(test);

      { // Checks the one argument constructor of tweetNode
        // Create two TweetNodes and set the next node

        Tweet tweet1 = new Tweet(new User("user1"), "This is tweet1");
        TweetNode node1 = new TweetNode(tweet1);
        Tweet tweet2 = new Tweet(new User("user2"), "This is tweet2");
        TweetNode node2 = new TweetNode(tweet2);
        node1.setNext(node2);

        // Check that the next node is set correctly
        if (!node1.getNext().getTweet().equals(node2.getTweet())) {
          return false;
        }

        // Check that the Tweet object is set correctly
        if (node1.getTweet() != tweet1) {
          return false;
        }

        // Check that the next TweetNode is set correctly
        if (!node2.getTweet().equals(tweet2)) {
          return false;
        }
        if (node2.getNext() != null) {
          return false;
        }
      }

      { // Checks the two argument constructor of tweetNode
        Tweet tweet3 = new Tweet(new User("user3"), "Tweet3");
        Tweet tweet4 = new Tweet(new User("user4"), "Tweet4");
        TweetNode node3 = new TweetNode(tweet3);
        TweetNode node4 = new TweetNode(tweet4, node3);

        if (node4.getTweet() != tweet4) {
          return false;
        }
        if (node4.getNext() != node3) {
          return false;
        }

      }

      return true;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Tests the TwitterFeed class.
   * 
   * @return true if all cases pass, false otherwise.
   */

  public static boolean testAddTweet() {
    try {
      // Initialize dateGenerator
      Calendar test = Calendar.getInstance();
      test.set(2012, Calendar.MAY, 22, 14, 46, 03);
      Tweet.setCalendar(test);
      TwitterFeed feed = new TwitterFeed();

      // checks if feed has any nodes

      if (feed.size() != 0) {
        return false;
      }
      // checks if feed is empty
      if (!feed.isEmpty()) {
        return false;
      }
      // Add a tweet to the beginning of the feed and verify that it is the head and tail
      Tweet tweet1 = new Tweet(new User("user1"), "First Tweet");
      feed.addFirst(tweet1);

      if (feed.isEmpty()) {
        return false;
      }
      if (feed.size() != 1) {
        return false;
      }
      if (!feed.getHead().equals(tweet1)) {
        return false;
      }
      if (!feed.getTail().equals(tweet1)) {
        return false;
      }
      if (!feed.get(0).equals(tweet1)) {
        return false;
      }



      return true;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Test the tweet class
   * 
   * @return true if all cases pass, else false.
   */
  public static boolean testTweet() {
    try {
      // test with a the date not set
      try {
        Tweet tweetNull = new Tweet(new User("userNull"), "This is the null tweet");

      } catch (IllegalStateException e) {
        // Do nothing
      }


      // Initialize dateGenerator
      Calendar test = Calendar.getInstance();
      test.set(2012, Calendar.MAY, 22, 14, 46, 03);
      Tweet.setCalendar(test);
      TwitterFeed feed = new TwitterFeed();

      // Initialize dateGenerator

      // Create a test user
      User testUser = new User("testUser");

      // Test creating a tweet
      String tweetText = "This is a test tweet";
      Tweet testTweet = new Tweet(testUser, tweetText);

      try {
        Tweet testweet1 = new Tweet(null, "test1");
        System.err.println("1");
        return false;
      } catch (NullPointerException e) {
        // Nothing happens
      }
      try {
        Tweet testtweet2 = new Tweet(testUser, null);
        System.err.println("2");
        return false;
      } catch (NullPointerException e) {
        // Nothing happens
      }



      // Test getText() method
      if (testTweet.getText() == null || !testTweet.getText().equals(tweetText)) {
        System.err.println("3");
        return false;
      }

      // Test getTotalEngagement() method
      if (testTweet.getTotalEngagement() != 0) {
        System.err.println("4");
        return false;
      }

      // Test isUserVerified() method
      if (testTweet.isUserVerified()) {
        System.err.println("5");
        return false;
      }

      // Test getLikesRatio() method
      if (testTweet.getLikesRatio() != -1) {
        System.err.println("6");
        return false;
      }

      // Test like() method
      testTweet.like();
      if (testTweet.getTotalEngagement() != 1) {
        System.err.println("7");
        return false;
      }



      // Test retweet() method
      testTweet.retweet();
      if (testTweet.getTotalEngagement() != 2) {
        System.err.println("8");
        return false;
      }

      // Test equals() method
      Tweet sameTweet = new Tweet(testUser, tweetText);
      if (!testTweet.equals(sameTweet)) {
        System.err.println("9");
        return false;
      }

      // Test toString() method


      String expected = "tweet from " + testUser.toString() + " at " + test.getTime().toString()
          + ":\n-- This is a test tweet\n-- likes: 1\n-- retweets: 1";
      if (testTweet.toString() == null || !testTweet.toString().equals(expected)) {
        System.err.println("toString() method test failed");
        
        return false;
      }

      // All tests passed
      return true;
    } catch (Exception e) {
      return false;
    }

  }

  /**
   * Tests the User class by creating users with various data types and verifying that they are
   * stored correctly.
   * 
   * @return true if all test cases pass, else false.
   */

  public static boolean testUser() {
    try {
      User user1 = new User("testUser");
      // User user2 = new User(null);

      // Verify that the user is not initially verified
      if (user1.isVerified()) {

        return false;
      }

      // Verify that the user is verified after calling verify()
      user1.verify();
      if (!user1.isVerified()) {

        return false;
      }

      // Verify that the user's handle is correct
      if (!user1.getUsername().equals("testUser")) {

        return false;
      }
      // Verify that constructor handles null values
      try {
        new User(null);

        return false;
      } catch (IllegalArgumentException e) {
        // Expected exception, do nothing
      }

      try {
        new User("*");

        return false;
      } catch (IllegalArgumentException e) {
        // Expected exception, do nothing
      }

      // // Verify that verify() method handles null values
      // try {
      // user2.verify();
      // System.err.print("5");
      // return false;
      // } catch (NullPointerException e) {
      // // Expected exception, do nothing
      // }

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
    return true;
  }

  /**
   * Tests the insert() and get() methods in the TwitterFeed class by adding tweets to an empty feed
   * and verifying that they are stored and retrieved correctly.
   * 
   * @return true if all test cases pass, else false.
   */
  public static boolean testInsertTweet() {
    try {
      Calendar test = Calendar.getInstance();
      test.set(2012, Calendar.MAY, 22, 14, 46, 03);
      Tweet.setCalendar(test);
      TwitterFeed feed = new TwitterFeed();

      // Add three tweets with add() method
      Tweet tweet1 = new Tweet(new User("user1"), "First tweet");
      Tweet tweet2 = new Tweet(new User("user2"), "Second tweet");
      Tweet tweet3 = new Tweet(new User("user3"), "Third tweet");

      feed.add(0, tweet1);
      feed.add(1, tweet2);
      feed.add(2, tweet3);

      // Verify that size is correct
      if (feed.size() != 3) {
        return false;

      }

      // Verify that get() method returns the expected tweets
      if (!feed.get(0).equals(tweet1)) {
        return false;
      }
      if (!feed.get(1).equals(tweet2)) {
        return false;
      }
      if (!feed.get(2).equals(tweet3)) {
        return false;
      }
      if (!feed.getHead().equals(tweet1)) {
        return false;
      }
      if (!feed.getTail().equals(tweet3)) {
        return false;
      }

      return true;
    } catch (Exception e) {
      return false;
    }
  }

  /**
   * Tests the delete() and get() methods in the TwitterFeed class by adding tweets to a feed,
   * deleting tweets, and verifying that they are removed and retrieved correctly.
   * 
   * @return true if all test cases pass, else false
   */

  public static boolean testDeleteTweet() {
    try {
      TwitterFeed feed = new TwitterFeed();

      // Add five tweets
      Tweet tweet1 = new Tweet(new User("user1"), "First tweet");
      Tweet tweet2 = new Tweet(new User("user2"), "Second tweet");
      Tweet tweet3 = new Tweet(new User("user3"), "Third tweet");
      Tweet tweet4 = new Tweet(new User("user4"), "Fourth tweet");
      Tweet tweet5 = new Tweet(new User("user5"), "Fifth tweet");

      feed.addLast(tweet1);
      feed.addLast(tweet2);
      feed.addLast(tweet3);
      feed.addLast(tweet4);
      feed.addLast(tweet5);

      // Verify tail is correct before deletion
      if (!feed.getTail().equals(tweet5)) {
        return false;
      }

      // Remove last tweet and verify tail is updated correctly
      feed.delete(feed.size() - 1);
      if (!feed.getTail().equals(tweet4)) {
        return false;
      }

      // Verify head is correct before deletion
      if (!feed.getHead().equals(tweet1)) {
        return false;
      }

      // Remove first tweet and verify head is updated correctly
      feed.delete(0);
      if (!feed.getHead().equals(tweet2)) {
        return false;
      }

      // Remove middle tweet and verify get() returns expected tweet
      Tweet deletedTweet = feed.delete(1);
      if (!deletedTweet.equals(tweet3)) {
        return false;
      }
      if (!feed.get(1).equals(tweet4)) {
        return false;
      }

      return true;
    } catch (Exception e) {
      return false;
    }


  }

  /**
   * Tests the iterator() method in the TwitterFeed class by iterating through a feed and verifying
   * that the tweets are returned in chronological order.
   * 
   * @return true if all test cases pass, else false.
   */
  public static boolean testChronoTwiterator() {
    try {
      TwitterFeed feed = new TwitterFeed();

      User u1 = new User("u1");
      User u2 = new User("u2");
      User u3 = new User("u3");

      Tweet t1 = new Tweet(u1, "Hello world!");
      Tweet t2 = new Tweet(u2, "How are you doing?");
      Tweet t3 = new Tweet(u3, "This is a test tweet.");

      feed.addLast(t1);
      feed.addLast(t2);
      feed.addLast(t3);

      Iterator<Tweet> iterator = feed.iterator();

      for (Tweet tweet : feed) {
        if (!tweet.equals(iterator.next())) {
          return false;
        }
      }

      return true;
    } catch (Exception e) {
      return false;
    }
  }



  public static boolean testVerifiedTwiterator() {
    try {
      // return false;
      TwitterFeed feed = new TwitterFeed();
      // creat three tweets
      // use add last

      User u1 = new User("u1");
      User u2 = new User("u2");
      User u3 = new User("u3");

      Tweet t1 = new Tweet(u1, "Hello world!");
      Tweet t2 = new Tweet(u2, "How are you doing?");
      Tweet t3 = new Tweet(u3, "This is a test tweet.");

      feed.addLast(t1);
      feed.addLast(t2);
      feed.addLast(t3);

      String expected = t1.toString() + t2.toString() + t3.toString();
      String actual = "";
      for (Tweet tweet : feed) {
        actual += tweet.toString();
      }

      if (!actual.equals(expected)) {
        return false;
      }
      return true;
    } catch (Exception e) {
      return false;
    }

  }

  public static boolean testRatioTwiterator() {
    try {
      TwitterFeed feed = new TwitterFeed();

      // create some tweets and add them to the feed
      User u1 = new User("u1");
      User u2 = new User("u2");
      User u3 = new User("u3");

      Tweet t1 = new Tweet(u1, "tweet ratio of 0.6");
      t1.like();
      t1.like();
      t1.like();
      t1.retweet();
      t1.retweet();

      Tweet t2 = new Tweet(u2, "tweet ratio of 0.8");
      t2.like();
      t2.like();
      t2.like();
      t2.like();
      t2.like();
      t2.retweet();
      t2.retweet();
      t2.retweet();
      t2.retweet();
      t2.retweet();

      Tweet t3 = new Tweet(u3, "tweet ratio of 0.4");
      t3.like();
      t3.retweet();
      t3.retweet();
      t3.retweet();
      t3.retweet();

      Tweet t4 = new Tweet(u1, "tweet ratio of 0.9");
      t4.like();
      t4.like();
      t4.like();
      t4.like();
      t4.like();
      t4.retweet();
      t4.retweet();
      t4.retweet();
      t4.retweet();
      t4.retweet();

      feed.addLast(t1);
      feed.addLast(t2);
      feed.addLast(t3);
      feed.addLast(t4);


      Iterator<Tweet> iterator = feed.iterator();

      for (Tweet tweet : feed) {
        if (!tweet.equals(iterator.next())) {
          return false;
        }
      }

      return true;
    } catch (Exception e) {
      return false;
    }
  }


  public static void main(String[] args) {
    System.out.println("TestNode: " + testNode());
    System.out.println("TestAddTweet: " + testAddTweet());
    System.out.println("TestTweet: " + testTweet());
    System.out.println("TestUsers: " + testUser());


    System.out.println("Test InserTweet: " + testInsertTweet());
    System.out.println("Test DeleteTweet: " + testDeleteTweet());
    System.out.println("Test ChronoTwiterator: " + testChronoTwiterator());
    System.out.println("TestRatio: " + testRatioTwiterator());
    System.out.println("Test VerifiedTwiterator: " + testVerifiedTwiterator());


  }

}
