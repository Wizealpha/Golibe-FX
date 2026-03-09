Feature: Manage user profiles
  As a system user or application client
  I want to create, update, delete, restore, and search user profiles
  So that I can maintain accurate and up-to-date user information

  Background:
    Given the user profile repository is available

  # --- CREATE USER PROFILE ---
  @create-profile
  Scenario: Successfully create a new user profile
    Given a unique user ID "123e4567-e89b-12d3-a456-426614174000"
    And a username "richard"
    And an email "richard@example.com"
    And a phone number "+2348012345678"
    And an address "12 Broad Street, Lagos"
    And a date of birth "1995-05-10"
    When I attempt to create a new user profile
    Then the profile should be created successfully
    And the repository should contain the new profile

  @create-profile-duplicate-email
  Scenario: Fail to create a profile when email already exists
    Given an existing user profile with email "richard@example.com"
    When I attempt to create a user profile with email "richard@example.com"
    Then the creation should fail with error "Email already exists"

  # --- FIND USER PROFILE ---
  @find-profile
  Scenario: Find a user profile by ID
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I search for the user profile by ID
    Then the profile should be returned successfully

  # --- UPDATE USER PROFILE ---
  @update-contact
  Scenario: Update user contact details successfully
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    And a new email "richard.new@example.com"
    And a new phone number "+2348098765432"
    When I update the user's contact information
    Then the profile should be updated successfully
    And the repository should persist the changes

  # --- DELETE & RESTORE USER PROFILE ---
  @soft-delete
  Scenario: Soft delete a user profile
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I soft delete the user profile with reason "User requested deletion"
    Then the profile should be marked as deleted
    And the repository should persist the changes

  @restore-profile
  Scenario: Restore a previously deleted user profile
    Given a soft-deleted user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I restore the user profile
    Then the profile should be reactivated
    And the repository should persist the changes

  @hard-delete
  Scenario: Hard delete a user profile
    Given an existing user profile with ID "123e4567-e89b-12d3-a456-426614174000"
    When I hard delete the user profile
    Then the profile should be permanently removed from the repository
