@CreateUserProfile
Feature: Create User Profile
  As an application
  I want to create a new user profile
  So that the user can be onboarded according to business rules

  Background:
    Given a valid email format
    And a valid phone number
    And the user is above the minimum age

  Scenario: Successfully create a user profile
    Given a new user with id "user-1", username "john_doe", email "john@example.com", phone "08012345678", address "123 Street", and date of birth "1990-01-01"
    When I create the user profile
    Then the user profile should be created with the given details

  Scenario: Fail to create user profile with invalid email
    Given a new user with id "user-2", username "jane_doe", email "invalid_email", phone "08012345678", address "123 Street", and date of birth "1990-01-01"
    When I create the user profile
    Then the creation should fail with "Invalid email"

  Scenario: Fail to create user profile with invalid phone
    Given a new user with id "user-3", username "jane_doe", email "jane@example.com", phone "invalid_phone", address "123 Street", and date of birth "1990-01-01"
    When I create the user profile
    Then the creation should fail with "Invalid phone"

  Scenario: Fail to create user profile under minimum age
    Given a new user with id "user-4", username "jane_doe", email "jane@example.com", phone "08012345678", address "123 Street", and date of birth "2015-01-01"
    When I create the user profile
    Then the creation should fail with "Date of birth does not meet age policy"
