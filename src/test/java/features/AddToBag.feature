Feature: Sauce demo site is used to add the merchandize products to cart

Scenario: User able to checkout the product which is added in cart


Given Register user able to login with valis credientials "standard_user" and "secret_sauce"
And User want to purchase "Sauce Labs Backpack" product and add to bag
And User confirm the added product and checkout with purchase details
| firstName | lastName | postalCode |
| FirstName1 | LastName1 | 641109 |
Then User able to validate and confirm the added product is correct or not
