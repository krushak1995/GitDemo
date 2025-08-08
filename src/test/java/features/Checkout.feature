Feature: Search for product and place the order

@PlaceOrder
Scenario Outline: Search for product name on home page and offer page and validate both of them
Given User is on home page of Greencart
When User Search for <Name> on home page and get the complete product name
And Added 3 items of the selected product to cart
Then User proceed to Checkout and validate the <Name> items in checkout page
And verify user has ability to enter promo code and place the order

Examples: 
| Name |
| Tom  |
