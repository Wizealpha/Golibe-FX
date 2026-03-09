Feature: User Profile Security
  As the system
  I want to secure user profiles
  So that accounts are locked after repeated failed login attempts and can be unlocked when needed

  Background:
    Given the user profile repository is available

  @failed-login
  Scenario: Lock a user profile after exceeding failed login attempts
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When the user enters a wrong password 3 times
    Then the user profile should be locked with reason "Exceeded maximum login attempts"

  @reset-failed-login
  Scenario: Reset failed login attempts after successful login
    Given a locked user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I reset failed login attempts for the user
    Then the failed login attempts should be cleared
Feature: Manage user profile security
  As the system
  I want to secure user profiles
  So that accounts are locked after repeated failed login attempts and can be unlocked when needed

  Background:
    Given the user profile repository is available

  @failed-login-progressive
  Scenario: Register failed login attempts but not yet lock the account
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    And the failed login attempt count is 1
    When I register another failed login attempt with lock threshold 3
    Then the failed attempts count should become 2
    And the account should remain unlocked

  @failed-login-lock
  Scenario: Lock user account after exceeding failed login attempts
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    And the failed login attempt count is 2
    When I register another failed login attempt with lock threshold 3
    Then the failed attempts count should become 3
    And the account should be locked with reason "Exceeded maximum login attempts"

  @failed-login-direct-lock
  Scenario: Lock a user profile after exceeding failed login attempts directly
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When the user enters a wrong password 3 times
    Then the user profile should be locked with reason "Exceeded maximum login attempts"

  @reset-failed-login
  Scenario: Reset failed login attempts after successful login
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    And the failed login attempt count is 3
    When I reset failed login attempts for the user
    Then the failed attempts count should be 0

  @force-lock
  Scenario: Force lock a user profile
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I force lock the account with reason "Suspicious activity"
    Then the account should be locked with reason "Suspicious activity"

  @force-unlock
  Scenario: Force unlock a locked user profile
    Given a locked user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I force unlock the account
    Then the account should become unlocked

  @force-lock
  Scenario: Force lock a user profile
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I force lock the profile with reason "Suspicious activity"
    Then the profile should be locked with reason "Suspicious activity"

  @force-unlock
  Scenario: Force unlock a locked user profile
    Given a locked user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I force unlock the user profile
    Then the profile should be unlocked successfully
