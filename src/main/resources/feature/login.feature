Feature: login feature

Scenario: Login with valid credential
  Given User opens home page  and click on form Authentication
  When  user enter valid username and password and then click on login button
  Then  user is directed to secure area page and success massage appears

  Scenario Outline: Login with in]valid credentials

    Given User opens home page  and click on form Authentication
    When  user enter invalid "<username>" and "<password>" and then click on login button
    Then  Error massage appears

    Examples:
      | username |password |
      |ahmed     |SuperSecretPassword!|
      |amr       |amr@123             |
      |omar      |omar@123            |

