@cart2
Feature: ordering product with invalid quantity
Scenario Outline: Change to invalid quantity
Given when he enters "<fisher>"
When he enters the "<quans>"
Then system should display the error

Examples:
| fisher | quans |
| FI-SW-02 | w2e3r4 |
