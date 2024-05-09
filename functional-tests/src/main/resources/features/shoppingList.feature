Feature: Shopping list feature

  Scenario: User creates shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When shopping list is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    Then shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK   |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK   |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK   |


  Scenario: User retrieves existing shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    Given shopping list is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    When user requests existing shopping list
    Then shopping list with status "ACTIVE" is returned with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK   |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK   |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK   |

  Scenario: User archives existing shopping list
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    Given shopping list is requested from tags "testUser1_tag1,testUser1_tag2,testUser1_tag3"
    And shopping list with status "ACTIVE" is created with products as map
      | productName  | price | pricePerKg | source |
      | MockProduct8 | 8 eur | 8 eur/kg   | MOCK   |
      | MockProduct1 | 1 eur | 1 eur/kg   | MOCK   |
      | MockProduct2 | 2 eur | 2 eur/kg   | MOCK   |
    When user archives shopping list
    Then shopping list is archived and has status EXECUTED