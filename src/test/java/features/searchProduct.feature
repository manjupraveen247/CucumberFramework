Feature: Search and Place the order the order for product

@OffersPage
Scenario Outline: Search experience for product search in both home and offer page

Given User is on Green Kart landing page
When User searched with short name <ProductName> and extracted actual name of product
Then User goes and search for same short name <ProductName>> in offers page 
And Validate product name in offers page matches with landing page

Examples:
|ProductName |
|Tom | 
|Beet |
