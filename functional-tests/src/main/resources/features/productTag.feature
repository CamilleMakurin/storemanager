Feature: ProductTag feature

  Scenario: User requests all tags
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user requests product tags
    Then list of product tags is returned
      | tagName        |
      | testUser1_tag1 |
      | testUser1_tag2 |
      | testUser1_tag3 |

  Scenario: User creates tag
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user creates tag with random name with products
      | productName         | price  | pricePerKg | source | imageLink                                                                                                                                             |
      | Ftest Mock product1 | 11 eur | 11 eur/kg  | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | Ftest Mock product2 | 21 eur | 21 eur/kg  | MOCK2  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
    Then product tag is created
    Then do product tag clean up

  Scenario: User requests all tags that were created by other user
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user adds user to new group
      | id                                   | name      | password   | role |
      | c4ec1e7b-ba28-4f04-91e1-61fc1b96f169 | testUser3 | ********** | USER |
    And user logs in with username "testUser3" and with password "testUser3Pswrd"
    And user requests product tags
    Then list of product tags is returned
      | tagName        |
      | testUser1_tag1 |
      | testUser1_tag2 |
      | testUser1_tag3 |
    Then clean up user group

  Scenario: User requests all tags that were created by other user while having own tags
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user adds user to new group
      | id                                   | name      | password   | role |
      | 32c533ff-8ee8-4822-85ab-90de8040105f | testUser2 | ********** | USER |
    And user logs in with username "testUser2" and with password "testUser2Pswrd"
    And user requests product tags
    Then list of product tags is returned
      | tagName        |
      | testUser1_tag1 |
      | testUser1_tag2 |
      | testUser1_tag3 |
      | testUser2_tag1 |
      | testUser2_tag2 |
      | testUser2_tag3 |
    Then clean up user group
