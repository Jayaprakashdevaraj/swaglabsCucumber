Feature: Sauce demo site is used to add the merchandize products to cart

Scenario Outline:User able to checkout the product which is added in cart


Given Register user able to login with valis credientials "standard_user" and "secret_sauce"
And User want to multiple purchase "<product_Name>" product and add to bag
And User confirm the added product and checkout with purchase details
| firstName | lastName | postalCode |
| <first_Name> | <last_Name> | <postal_code> |
Then User able to validate and confirm the all "<product_Name>" producta are added or not

Examples:
|	product_Name	|	first_Name	|	last_Name	|	postal_code	|
|	Sauce Labs Backpack	|	FirstName1	|	LastName1	|	641109	|
|	Sauce Labs Bike Light	|	FirstName2	|	LastName2	|	560008	|