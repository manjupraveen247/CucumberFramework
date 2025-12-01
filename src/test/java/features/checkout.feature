Feature: Search and Place the order the order for product

@PlaceOrder
Scenario Outline: Search experience for product search in both home and offer page

Given User is on Green Kart landing page
When User searched with short name <ProductName> and extracted actual name of product
And Added "3" items of the selected product to the cart
Then User proceeds to checkout and validate the <ProductName> items in checkout page
And Validate user has ability to enter promo code and place the order


Examples:
|ProductName |
|Tom | 

