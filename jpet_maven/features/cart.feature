@cart1
Feature: Ordering the product
Scenario Outline: Changing the qunatity 
Given when user selects the product with "<fish>"
When user tries to change the qunatity "<quan>" 
Then system should update the quantity

Examples:
| fish |
| FI-SW-02 |




