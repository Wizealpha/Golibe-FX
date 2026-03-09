@UserSecurityAndLoginAttempts

Feature: User Security / Login Attempts
  As an application
  I want to manage failed login attempts
  So that I can protect accounts from brute force attacks

  Scenario: Register failed login attempts
    Given an active user with 0 failed logins
    When I register 1 failed login attempt with lock threshold 3
    Then the user's failed login count should be 1

  Scenario: Reset failed login attempts
    Given an active user with 2 failed login attempts
    When I reset failed login attempts
    Then the user's failed login count should be 0

  Scenario: Force lock a user
    Given an active user
    When I force lock the user with reason "Admin action"
    Then the user's status should be LOCKED

  Scenario: Force unlock a user
    Given a locked user
    When I force unlock the user
    Then the user's status should be ACTIVE
