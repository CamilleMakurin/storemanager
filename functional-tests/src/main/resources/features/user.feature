dFeature: User feature

  Scenario: New user registration
    When client sends new user registration request with user name "ftestUser" and password "1234567890"
    Then new user is created and token is sent back to client
    Then do user clean up

  Scenario: Get all users with Admin user
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When client requests all users without query
    Then users are returned
      | id                                   | name      | password   | role  |
      | 3aa22301-708d-487d-a5c3-926f6cf5d0b3 | testUser1 | ********** | ADMIN |
      | 32c533ff-8ee8-4822-85ab-90de8040105f | testUser2 | ********** | USER  |
      | 32c533ff-8ee8-4822-85ab-90de8020505d | u1        | ********** | USER  |

  Scenario: Get all users with non-Admin user
    Given user is logged in with username "testUser2" and with password "testUser2Pswrd"
    When client requests all users without query
    Then response status is Server Error and contains message "Unauthorized"

  Scenario: Get users using query
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When client requests all users with query "u"
    Then users are returned
      | id                                   | name | password   | role |
      | 32c533ff-8ee8-4822-85ab-90de8020505d | u1   | ********** | USER |