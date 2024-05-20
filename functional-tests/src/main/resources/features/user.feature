Feature: User feature

  Scenario: New user registration
    When client sends new user registration request with user name "ftestUser" and password "1234567890"
    Then new user is created and token is sent back to client
    Then do user clean up
