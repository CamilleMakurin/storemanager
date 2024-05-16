Feature: Login

  @ALL
  Scenario: User logs in successfully
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"

  @ALL
  Scenario: User logs in with wrong user name
    When user logs in with username "WRONG_USERNAME" and with password "testUser1Pswrd"
    Then response status is 500 and contains message "Wrong username or password"

  @ALL
  Scenario: User logs in with wrong password
    When user logs in with username "testUser1" and with password "WRONG_PASSWORD"
    Then response status is 500 and contains message "Wrong username or password"