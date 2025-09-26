Feature: eBay Search and Apply Filters
  As a user
  I want to search for products on eBay and apply filters
  So that I can see relevant search results

  Scenario: Apply Condition -> New filter and check results
    Given I navigate to "ebay website"
    When I search for search_mazda
    Then search results should be displayed
    And I print the number of obtained search results
    When I apply the Condition New filter
    Then I print the number of search results after applying Condition New filter
