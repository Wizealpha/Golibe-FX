Feature: List user profiles by status
  As an admin
  I want to list and fetch user profiles by their status
  So that I can manage active, locked, or deleted users effectively

  Background:
    Given the user profile repository is available

  @list-active
  Scenario: List all active user profiles
    Given multiple user profiles exist with various statuses
    When I request all user profiles with status "ACTIVE"
    Then only profiles with status "ACTIVE" should be returned

  @list-locked
  Scenario: List all locked user profiles
    Given multiple user profiles exist with various statuses
    When I request all user profiles with status "LOCKED"
    Then only profiles with status "LOCKED" should be returned

  @list-deleted
  Scenario: List all deleted user profiles
    Given multiple user profiles exist with various statuses
    When I request all user profiles with status "DELETED"
    Then only profiles with status "DELETED" should be returned
