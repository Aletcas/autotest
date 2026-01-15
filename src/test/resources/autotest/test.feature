Feature: Playwright Tests
                   #header
   # LogoTest
  Scenario: Check logo
    Given I open the website
    When I check for the logo
    Then I verify the logo is displayed

    # PhoneTest
  Scenario: Phone number display
    Given I open the website
    Then I should see phone number displayed
    And phone number should be clickable

  # TitleAndCartTest
  Scenario: Check page title
    Given I open the website
    When I check the page title
    Then I click on the cart item

                   #Catalog

    #  CatalogItemsTest
  Scenario: Check catalog items
    Given I open the website
    When I check the catalog items
    Then I verify catalog items are displayed

     #H1Test
  Scenario: Check page H1
    Given I open the website
    When I check for the H1 header

     #NavigationMenuTest
  Scenario: Check navigation menu
    Given I open the website
    When I check for the pagination number
    Then I verify the pagination is displayed

                   #filter
  #CatalogFilterTest
  Scenario: Category dropdown contains all expected options
    Given I open the website
    When I click on the category dropdown
    Then the dropdown should contain all expected categories:
      | Категория       |
      | Все категории   |
      | Самокаты        |
      | Велосипеды      |
      | Телефоны        |
      | Гаджеты         |
      | Аудио           |
      | Скутеры и скейты|
      | Дроны           |


 #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Самокаты" category
    Given I open the website
    When I select "Самокаты" from category dropdown
    And I click "Применить" button
    Then I should see only "Самокаты" products

 #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Велосипеды" from category dropdown
    And I click "Применить" button
    Then I should see only "Велосипеды" products

  #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Телефоны" from category dropdown
    And I click "Применить" button
    Then I should see only "Телефоны" products

  #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Гаджеты" from category dropdown
    And I click "Применить" button
    Then I should see only "Гаджеты" products

  #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Аудио" from category dropdown
    And I click "Применить" button
    Then I should see only "Аудио" products

  #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Скутеры и скейты" from category dropdown
    And I click "Применить" button
    Then I should see only "Скутеры и скейты" products

  #CatalogCategoryFilterTest
  @filter
  Scenario: Filter products by "Велосипеды" category
    Given I open the website
    When I select "Дроны" from category dropdown
    And I click "Применить" button
    Then I should see only "Дроны" products

   # ViewAllButtonTest
  Scenario: Check View all button
    Given I open the website
    When I check the View all button
    Then I verify the View all button redirects



                    #Footer
  # FooterTest
  Scenario: Check footer
    Given I open the website
    When I check for the footer
    Then I verify the footer is displayed

#card
