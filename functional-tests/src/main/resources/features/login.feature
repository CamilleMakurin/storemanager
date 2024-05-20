Feature: Login feature

  Scenario: User logs in successfully
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"

  Scenario: User logs in with wrong user name
    When user logs in with username "WRONG_USERNAME" and with password "testUser1Pswrd"
    Then response status is 500 and contains message "Wrong username or password"

  Scenario: User logs in with wrong password
    When user logs in with username "testUser1" and with password "WRONG_PASSWORD"
    Then response status is 500 and contains message "Wrong username or password"