Feature: User Group feature

  Scenario: New user group registration
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user adds user to new group
      | id                                   | name      | password   | role |
      | 32c533ff-8ee8-4822-85ab-90de8040105f | testUser2 | ********** | USER |

    Then new group is created
    Then clean up user group
