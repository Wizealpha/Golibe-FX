@UserRepositoryOperations

Feature: User Repository Operations
  As an application
  I want to perform repository-related operations on user profiles
  So that I can retrieve and manage users from persistence

  Background:
    Given a user repository exists
    And the repository contains the following users:
      | id      | username   | email             | status   |
      | user-1  | john_doe   | john@example.com  | ACTIVE   |
      | user-2  | jane_doe   | jane@example.com  | DEACTIVATED |

  Scenario: Find user by ID
    When I request the user with id "user-1"
    Then the user profile should be returned with username "john_doe" and email "john@example.com"

  Scenario: Fail to find non-existent user by ID
    When I request the user with id "user-999"
    Then no user profile should be returned

  Scenario: Find user by email
    When I request the user with email "jane@example.com"
    Then the user profile should be returned with username "jane_doe" and id "user-2"

  Scenario: Fail to find user with non-existent email
    When I request the user with email "nonexistent@example.com"
    Then no user profile should be returned

  Scenario: Find all users by status ACTIVE
    When I request all users with status ACTIVE
    Then the list of users should contain 1 user
    And the username of the first user should be "john_doe"

  Scenario: Find all users by status DEACTIVATED
    When I request all users with status DEACTIVATED
    Then the list of users should contain 1 user
    And the username of the first user should be "jane_doe"

  Scenario: Hard delete a user
    Given a user with id "user-2" exists
    When I hard delete the user
    Then the user with id "user-2" should no longer exist in the repository
