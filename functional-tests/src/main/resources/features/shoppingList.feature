Feature: Shopping list feature

  Scenario: User creates shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |

  Scenario: User retrieves existing shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    Given shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    When user requests existing shopping list
    Then shopping list with status "ACTIVE" is returned with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |

  Scenario: User archives existing shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    Given shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    And shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |
    When user archives shopping list
    Then shopping list is archived and has status EXECUTED

  Scenario: User creates shopping list and then creates new
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    Given shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |
    When shopping list creation is requested from tags "testUser1_tag2,testUser1_tag3"
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |
    And previous shopping list gets archived and has status INACTIVE







  Scenario: User creates shopping list and user from same user group retrieves it
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    And user adds user to new group
      | id                                   | name      | password   | role |
      | 32c533ff-8ee8-4822-85ab-90de8040105f | testUser2 | ********** | USER |

    When shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |

    When user logs in with username "testUser2" and with password "testUser2Pswrd"
    And user requests existing shopping list
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |
    Then clean up user group

  Scenario: User archives existing shopping list and other user from group retrieves it
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    And user adds user to new group
      | id                                   | name      | password   | role |
      | 32c533ff-8ee8-4822-85ab-90de8040105f | testUser2 | ********** | USER |
    Given shopping list creation is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    And shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK1  |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK1  |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK1  |
    When user archives shopping list
    Then shopping list is archived and has status EXECUTED
    When user logs in with username "testUser2" and with password "testUser2Pswrd"
    And user archives shopping list
    Then shopping list is archived and has status EXECUTED
    Then clean up user group

