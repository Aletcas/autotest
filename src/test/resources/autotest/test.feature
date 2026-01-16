Feature: Playwright Tests

  # ==================== HEADER ====================

  @header
  Scenario: Check logo
    Given I open the website
    When I check for the logo
    Then I verify the logo is displayed

  @header
  Scenario: Phone number display
    Given I open the website
    Then I should see phone number displayed
    And phone number should be clickable

  @header
  Scenario: Check page title and cart
    Given I open the website
    When I check the page title
    Then I click on the cart item

  # ==================== CATALOG ====================

  @catalog
  Scenario: Check catalog items
    Given I open the website
    When I check the catalog items
    Then I verify catalog items are displayed

  @catalog
  Scenario: Check page H1 header
    Given I open the website
    When I check for the H1 header

  @catalog
  Scenario: Check navigation menu
    Given I open the website
    When I check for the pagination number
    Then I verify the pagination is displayed

  # ==================== FILTERS ====================

  @filter @category
  Scenario: Category dropdown contains all expected options
    Given I open the website
    When I click on the category dropdown
    Then the dropdown should contain all expected categories:
      | Категория        |
      | Все категории    |
      | Самокаты         |
      | Велосипеды       |
      | Телефоны         |
      | Гаджеты          |
      | Аудио            |
      | Скутеры и скейты |
      | Дроны            |

  @filter @category
  Scenario: Filter products by "Самокаты" category
    Given I open the website
    When I select "Самокаты" from category dropdown
    And I click "Применить" button
    Then I should see only "Самокаты" products

  @filter @category
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Велосипеды" from category dropdown
    And I click "Применить" button
    Then I should see only "Велосипеды" products

  @filter @category
  Scenario: Filter products by "Телефоны" category
    Given I open the website
    When I select "Телефоны" from category dropdown
    And I click "Применить" button
    Then I should see only "Телефоны" products

  @filter @category
  Scenario: Filter products by "Гаджеты" category
    Given I open the website
    When I select "Гаджеты" from category dropdown
    And I click "Применить" button
    Then I should see only "Гаджеты" products

  @filter @category
  Scenario: Filter products by "Аудио" category
    Given I open the website
    When I select "Аудио" from category dropdown
    And I click "Применить" button
    Then I should see only "Аудио" products

  @filter @category
  Scenario: Filter products by "Скутеры и скейты" category
    Given I open the website
    When I select "Скутеры и скейты" from category dropdown
    And I click "Применить" button
    Then I should see only "Скутеры и скейты" products

  @filter @category
  Scenario: Filter products by "Дроны" category
    Given I open the website
    When I select "Дроны" from category dropdown
    And I click "Применить" button
    Then I should see only "Дроны" products

  # ==================== PRICE FILTERS ====================

  # ==================== BUTTONS ====================

  @button
  Scenario: Check View all button
    Given I open the website
    When I check the View all button
    Then I verify the View all button redirects

  # ==================== FOOTER ====================

  @footer
  Scenario: Check footer
    Given I open the website
    When I check for the footer
    Then I verify the footer is displayed



