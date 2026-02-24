@tag
Feature: Place order in an ECommerce Website using data provided with incorrect login

  Background:
    Given User lands on the LoginPage of ECommerce Website

  @Negative_Run
  Scenario Outline: Negative Test of placing the order
    Given User logs in with incorrect Username <username> and get Error Code

    Examples:
      | username                     |
      | lamdulyandubhai@kokamada.com |
