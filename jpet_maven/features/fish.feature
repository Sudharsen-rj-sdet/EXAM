@Fish2
Feature: Seeing the products
Background: user is in fish page
Scenario: View list of product
When user selects the fish category
Then system displays the list of products

@fish1

Scenario Outline: See the products

When user selects the "<fish>" product
Then system navigates to next cart page

Examples:

| fish |
| FI-SW-02 |
