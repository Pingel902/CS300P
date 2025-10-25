//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: User class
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
 * A class that represents a user of Twitter account
 * 
 * @author blake
 *
 */
public class User {
  private boolean isVerified; // indicates if the user is verified
  private String username; // the username of the user

  /**
   * Creates a new User object with the specified username
   * 
   * @param username the username of the user
   * @throws IllegalArgumentException if the username is null, blank, or contains "*"
   */
  public User(String username) {
    if (username == null || username.contains("*")) {

      throw new IllegalArgumentException("Invalid Username");
    }

    this.username = username;
    isVerified = false;


  }

  /**
   * Returns the username of the user
   * 
   * @return the username of the user
   */

  public String getUsername() {
    return this.username;
  }

  /**
   * Returns a boolean indicating if the user is verified
   * 
   * @return true if the user is verified, else false
   */
  public boolean isVerified() {
    return (isVerified);
  }

  /**
   * Changes the status of verify for the user
   */
  public void verify() {
    isVerified = true;
  }

  /**
   * Changes the verify status to false
   */
  public void revokeVerification() {
    isVerified = false;
  }

  /**
   * Returns a string representation of the user in the format "@username" if the user is not
   * verified, and "@username*" if the user is verified.
   * 
   * @return a string representation of the user
   */
  @Override
  public String toString() {
    if (isVerified) {
      return "@" + username + "*";

    } else {
      return "@" + username;
    }
  }


}
