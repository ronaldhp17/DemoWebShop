#language:en

Feature: Product Purchase on Demo Web Shop
  As a user of the Demo Web Shop store
  I want register me into the page and select a product, manage it in the shopping cart, and fill out the payment form
  in order to successfully complete a purchase

  Background:
    Given the user navitates to the demowebshop page

  Scenario: user registration
    Given the user clicks the Register option
    When fill out the registration form with your gender, first name, last name, an email address, and a valid password
    And click the Register button
    Then the system should display the confirmation message “Your registration completed”

  Scenario: Successful purchase of a product using a credit card
    Given the user logs in
    And the user navigates to the Computers category and the Desktops subcategory
    When add one product to the shopping cart
    And go to the shopping cart
    And accept the terms and conditions and click Checkout
    And fills in the requested billing and shipping information
    And select Credit Card as the payment method
    And fill in the payment method information
    And confirm the order
    Then the system should display the confirmation message “Your order has been successfully processed!”