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



