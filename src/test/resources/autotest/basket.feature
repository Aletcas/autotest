Feature: Basket Functionality

  Background:
    Given I open the website

  @basket @smoke
  Scenario: Add single product to basket
    Given I open the website
    When I add first product to basket
    Then basket counter should be "1"
    And basket icon should be visible
    And basket counter should be visible
    And I should see product in basket

  @basket @smoke
  Scenario: Remove product from basket
    Given I open the website
    Given I have product in basket
    When I remove product from basket
    Then basket should be empty

  @basket @bug @known-issue
  Scenario: Change product quantity in basket
    Given I open the website
    Given I have product in basket
    When I increase product quantity to 2
    Then product quantity should be 2
    And basket counter should be "2"
    And total price should be correct

  @basket @bug @known-issue
  Scenario: Try to add product when already in basket
    Given I open the website
    Given I have product in basket
    When I try to add same product again
    Then product quantity should be 2
    And basket counter should be "2"