Feature: Products feature

  Scenario: User performs search from one source
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user performs product search with search string "test1" with sources "MOCK1" with limit "10"
    Then list of products is returned
      | id     | productName   | price | pricePerKg | source | imageLink                                                                                                                                             |
      | 100001 | Mock product1 | 1 eur | 1 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | 100002 | Mock product2 | 2 eur | 2 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | 100003 | Mock product3 | 3 eur | 3 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | 100004 | Mock product4 | 4 eur | 4 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | 100005 | Mock product5 | 5 eur | 5 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |

  Scenario: User performs search from two source
    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
    When user performs product search with search string "test2" with sources "MOCK1,MOCK2" with limit "10"
    Then list of products is returned
      | id     | productName   | price | pricePerKg | source | imageLink                                                                                                                                             |
      | 100001 | Mock product1 | 1 eur | 1 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
      | 100002 | Mock product2 | 2 eur | 2 eur/kg   | MOCK2  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |

##  Commented out due to bug: 108-search-result-is-cached-with-limit
##  Scenario: User performs search from one source with limit 2
##    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
##    When user performs product search with search string "test1" with sources "MOCK1" with limit "2"
##    Then list of products is returned
##      | id     | productName   | price | pricePerKg | source | imageLink                                                                                                                                             |
##      | 100001 | Mock product1 | 1 eur | 1 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
##      | 100002 | Mock product2 | 2 eur | 2 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
##
##  Commented out due to bug: 108-search-result-is-cached-with-limit
##  Scenario: User performs search from two sources with limit 2
##    Given user is logged in with username "testUser1" and with password "testUser1Pswrd"
##    When user performs product search with search string "test3" with sources "MOCK1,MOCK2" with limit "2"
##    Then list of products is returned
##      | id     | productName     | price | pricePerKg | source | imageLink                                                                                                                                             |
##      | 100001 | Mock product1_1 | 1 eur | 1 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
##      | 100002 | Mock product1_2 | 2 eur | 2 eur/kg   | MOCK1  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
##      | 200001 | Mock product2_1 | 1 eur | 1 eur/kg   | MOCK2  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
##      | 200002 | Mock product2_2 | 2 eur | 2 eur/kg   | MOCK2  | https://rimibaltic-res.cloudinary.com/image/upload/b_white,c_limit,dpr_1.0,f_auto,q_auto:low,w_350/d_ecommerce:backend-fallback.png/MAT_270939_KGM_LV |
