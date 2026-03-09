@UserLifecycleManagement

Feature: User Lifecycle Management
  As an application
  I want to manage user account states
  So that the user status can be controlled

  Scenario: Soft delete a user
    Given an active user
    When I soft delete the user with reason "Requested by user"
    Then the user's status should be DELETED

  Scenario: Restore a soft-deleted user
    Given a user with status DELETED
    When I restore the user
    Then the user's status should be ACTIVE

  Scenario: Lock and unlock a user
    Given an active user
    When I lock the user with reason "Security breach"
    Then the user's status should be LOCKED
    When I unlock the user
    Then the user's status should be ACTIVE

  Scenario: Suspend a user
    Given an active user
    When I suspend the user with reason "Policy violation"
    Then the user's status should be SUSPENDED

  Scenario: Reactivate a suspended user
    Given a user with status SUSPENDED
    When I reactivate the user
    Then the user's status should be ACTIVE

  Scenario: Deactivate a user
    Given an active user
    When I deactivate the user with reason "Voluntary deactivation"
    Then the user's status should be DEACTIVATED
