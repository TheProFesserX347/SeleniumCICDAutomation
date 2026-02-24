@tag
Feature: Place order in an ECommerce Website using data provided

  Background:
    Given User lands on the LoginPage of ECommerce Website

  @Full_Run
  Scenario Outline: Positive Test of placing the order
    Given User logs in with Username <username> and Password <password>
    When User adds a Product <productList> to the cart
    And User verifies the same Product <productList> is added to the cart
    And User provides Card and Address Details
    Then "Thankyou for the order." Confirmation Message is displayed
    And User is signed out of the ECommerce Page

    Examples:
      | username                     | password          | productList     |
      | lamdulyandubhai@kokamada.com | Lamdulyandubhai@1 | iphone 13 pro   |
      | lamdulyandubhai@kokamada.com | Lamdulyandubhai@1 | Zara Coat 3     |
      | lamdulyandubhai@kokamada.com | Lamdulyandubhai@1 | Adidas Original |