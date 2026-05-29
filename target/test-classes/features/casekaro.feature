
Feature: CaseKaro

  Scenario: Open Website

    Given User opens CaseKaro website
    When User clicks Mobile Covers
    And User searches iPhone 16 Pro
    And User selects iPhone 16 Pro suggestion
    And User selects first product
    And User adds Hard material
    And User adds Glass material
    And User adds Soft material
    And User opens cart
    Then All materials should be visible in cart
    And Print all product details