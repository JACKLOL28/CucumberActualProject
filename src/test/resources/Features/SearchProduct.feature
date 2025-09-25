Feature: Search and Place the order of the feature

  Scenario: Search experience for Home page and Offers page
    Given User is on Greencard landing page
    When user searches with short name "tom" and extract the actual name of the product
    And user searches with same short name in offers page to check if product exists
