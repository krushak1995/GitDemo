Feature: Search for product and place the order

@OffersPage
Scenario Outline: Search for product name on home page and offer page and validate both of them
Given User is on home page of Greencart
When User Search for <Name> on home page and get the complete product name
Then User search for <Name> on offer page and get the complete product name
And user validated the product name grab from home page and offer page

Examples: 
| Name |
| Tom  |
| Beet |