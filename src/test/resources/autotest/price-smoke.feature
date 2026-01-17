Feature: Price Filters Smoke Test

  @price @smoke
  Scenario: Check price filter basic functionality
    Given I open the website

    # Проверим текущие значения полей
    When I check current price filter values

    # Применим фильтр
    And I apply price filter with minimum "1000" and maximum "20000"

    # Проверим результат
    Then I should see at least 1 product
    And I should see products only with prices between "1000" and "20000"