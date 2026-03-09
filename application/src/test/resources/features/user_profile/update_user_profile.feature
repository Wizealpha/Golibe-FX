@UpdateUserProfile
Feature: Update User Profile
  As an application
  I want to update user profile information
  So that the user's data remains accurate

  Scenario: Update contact details successfully
    Given an existing user with email "old@example.com" and phone "08011111111"
    When I update the contact to email "new@example.com" and phone "08022222222"
    Then the user's email should be "new@example.com"
    And the user's phone should be "08022222222"

  Scenario: Fail to update contact with invalid email
    Given an existing user with email "old@example.com" and phone "08011111111"
    When I update the contact to email "bad_email" and phone "08022222222"
    Then the update should fail with "Invalid email"

  Scenario: Fail to update contact with invalid phone
    Given an existing user with email "old@example.com" and phone "08011111111"
    When I update the contact to email "new@example.com" and phone "bad_phone"
    Then the update should fail with "Invalid phone"

  Scenario: Update address successfully
    Given an existing user with address "Old Street"
    When I update the address to "New Street"
    Then the user's address should be "New Street"

  Scenario: Update username successfully
    Given an existing user with username "old_name"
    When I update the username to "new_name"
    Then the user's username should be "new_name"

  Scenario: Update date of birth successfully
    Given an existing user with date of birth "1990-01-01"
    When I update the date of birth to "1995-01-01"
    Then the user's date of birth should be "1995-01-01"

  Scenario: Fail to update date of birth below minimum age
    Given an existing user with date of birth "1990-01-01"
    When I update the date of birth to "2020-01-01"
    Then the update should fail with "DOB does not meet minimum age policy"
