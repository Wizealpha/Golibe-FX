Feature: Validate user profile data
  As the system
  I want to validate user profile fields (email, phone, DOB)
  So that invalid, duplicate, or inconsistent data is rejected

  Background:
    Given the user profile repository is available

  @validate-create
  Scenario: Validate new user profile creation successfully
    Given no existing user profile with email "richard@example.com"
    When I validate a new profile with:
      | username | richard              |
      | email    | richard@example.com  |
      | phone    | +2348012345678       |
      | dob      | 1995-05-10           |
    Then the validation should succeed
    And no exception should be thrown

  @duplicate-email
  Scenario: Fail validation when email already exists
    Given an existing user profile with email "richard@example.com"
    When I validate a new profile with email "richard@example.com"
    Then the validation should fail
    And I should see an error message containing "Email already exists"

  @invalid-email
  Scenario: Fail validation when email format is invalid
    When I validate a new profile with email "invalid-email"
    Then the validation should fail
    And I should see an error message containing "Invalid email"

  @invalid-phone
  Scenario: Fail validation when phone number is invalid
    When I validate a new profile with phone "1234"
    Then the validation should fail
    And I should see an error message containing "Invalid phone"

  @invalid-dob
  Scenario: Fail validation when DOB is below minimum age
    When I validate a new profile with dob "2015-01-01"
    Then the validation should fail
    And I should see an error message containing "Date of birth does not meet age policy"

  @validate-email-change
  Scenario: Validate email change successfully
    Given an email "new.email@example.com"
    When I validate the email change
    Then no validation errors should be returned
