# SauceDemo Automation Framework

A professional Selenium WebDriver Automation Framework built using **Java, Selenium, Cucumber (BDD), TestNG, Maven, Page Object Model (POM), PicoContainer (Dependency Injection), and Extent Reports**.

This project automates the **SauceDemo** e-commerce application and demonstrates real-world automation framework design by implementing industry-standard concepts such as reusable Page Object Model, Hooks, Dependency Injection, Data-Driven Testing, Cross-Browser Testing, HTML Reporting, and Screenshot Capture.

---

# Project Overview

This framework is designed to automate the complete user journey of the SauceDemo application, including:

- User Authentication
- Product Verification
- Shopping Cart
- Checkout
- End-to-End Purchase
- Product Sorting
- Menu Navigation
- Data-Driven Testing
- Cross-Browser Testing
- Reporting & Screenshots

The project follows the **Page Object Model (POM)** design pattern to improve maintainability, reusability, and scalability.

---

# Technologies Used

- Java
- Selenium WebDriver
- Cucumber (BDD)
- Gherkin
- TestNG
- Maven
- Page Object Model (POM)
- PicoContainer (Dependency Injection)
- Apache POI (Excel)
- Extent Reports
- Selenium Waits
- IntelliJ IDEA

---

# Framework Design

- Page Object Model (POM)
- Reusable Step Definitions
- Hooks
- Dependency Injection
- Driver Factory
- Shared PageContext
- Cross Browser Support
- Extent HTML Reporting
- Screenshot Capture
- Data Driven Framework

---

# Project Structure

```text
SauceDemoFramework
│
├── src
│
├── main
│   └── java
│       │
│       ├── pages
│       │      LoginPage.java
│       │      ProductPage.java
│       │      CartPage.java
│       │      CheckoutPage.java
│       │
│       └── driverInstance
│              PageContext.java
│              DriverFactory.java
│
└── test
    ├── java
    │
    │   ├── Hooks
    │   │      Hooks.java
    │   │
    │   ├── stepDefinitions
    │   │      LoginSteps.java
    │   │      ProductSteps.java
    │   │      CartSteps.java
    │   │      CheckoutSteps.java
    │   │
    │   └── testRunner
    │          Runner.java
    │
    └── resources
           extent.properties
```

---

# Automation Modules

## Module 1 – User Authentication

### Objective

Validate the complete login functionality of SauceDemo.

### Test Scenarios

- Successful Login
- Invalid Username
- Invalid Password
- Invalid Username & Password
- Empty Username
- Empty Password
- Empty Username & Password
- Locked User Login
- Logout Verification

### Concepts

- Login Automation
- Assertions
- Background
- Scenario Outline
- Parameterization
- Page Object Model

---

## Module 2 – Product Verification

### Objective

Validate the Products page.

### Test Scenarios

- Verify Products Page
- Verify Product Count
- Verify Product Names
- Verify Product Prices
- Verify Product Details
- Add Products to Cart
- Remove Products
- Cart Badge Verification

### Concepts

- WebElement Collections
- Product Validation
- Assertions
- Reusable Methods

---

## Module 3 – Shopping Cart

### Objective

Validate Shopping Cart functionality.

### Test Scenarios

- Add Single Product
- Add Multiple Products
- Remove Product
- Verify Cart Badge
- Continue Shopping
- Checkout Navigation

### Concepts

- Cart Operations
- Assertions
- Page Navigation

---

## Module 4 – Checkout

### Objective

Validate Checkout Information.

### Test Scenarios

- Enter Customer Details
- Continue Checkout
- Finish Order
- Verify Checkout Overview

### Concepts

- Form Automation
- Checkout Flow
- Assertions

---

## Module 5 – End-to-End Purchase

### Objective

Automate the complete purchase flow.

### Test Scenarios

- Login
- Add Products
- Cart Validation
- Checkout
- Order Completion
- Back Home

### Concepts

- End-to-End Testing
- Workflow Validation
- Reusable Framework

---

## Module 6 – Product Sorting & Filter Validation

### Objective

Validate product sorting functionality.

### Test Scenarios

- Name (A-Z)
- Name (Z-A)
- Price (Low-High)
- Price (High-Low)
- Selected Filter
- Dropdown Validation

### Concepts

- Select Class
- Java Collections
- ArrayList
- Collections.sort()
- Collections.reverse()
- Price Validation

---

## Module 7 – Menu Navigation & Browser Navigation

### Objective

Validate application navigation.

### Test Scenarios

- Menu Button
- All Items
- About Page
- Reset App State
- Logout
- Browser Back
- Browser Forward
- Browser Refresh

### Concepts

- Browser Navigation
- URL Validation
- Sidebar Navigation
- Assertions

---

## Module 8 – Data Driven Testing

### Objective

Execute tests using external Excel data.

### Test Scenarios

- Read Login Data
- Read Checkout Data
- Execute Multiple Test Data

### Concepts

- Apache POI
- Excel Reading
- Workbook
- Sheet
- Row
- Cell
- File Handling

---

## Module 9 – Cross Browser Testing

### Objective

Execute automation scripts on multiple browsers.

### Supported Browsers

- Google Chrome
- Microsoft Edge

### Concepts

- Driver Factory
- Browser Parameterization
- Reusable Driver Initialization
- Cross Browser Execution

---

## Module 10 – Reports & Screenshots

### Objective

Generate professional execution reports.

### Features

- Extent HTML Reports
- Spark Reports
- Automatic Screenshot Capture
- Failed Scenario Evidence
- Scenario Attachments

### Concepts

- Hooks
- Extent Reports
- Screenshot Capture
- Reporting
- Logging

---

# Concepts Covered

- Selenium WebDriver
- Java
- Maven
- Cucumber (BDD)
- Gherkin
- Feature Files
- Step Definitions
- Test Runner
- Page Object Model (POM)
- Hooks
- Dependency Injection (PicoContainer)
- Driver Factory
- PageContext
- Explicit Wait
- Assertions
- Scenario Outline
- Background
- Tags
- Data-Driven Testing
- Apache POI
- Cross Browser Testing
- Collections
- Select Class
- Browser Navigation
- Extent Reports
- Screenshot Capture

---

# Prerequisites

- Java JDK 21+
- IntelliJ IDEA
- Maven
- Google Chrome
- Microsoft Edge

---

# How to Run

1. Clone the repository

```bash
git clone https://github.com/<your-username>/SauceDemoFramework.git
```

2. Open the project in IntelliJ IDEA.

3. Update Maven dependencies.

4. Execute the Runner.java file.

5. View the generated Extent Report after execution.

---

# Learning Outcome

This project demonstrates how to build a scalable Selenium Automation Framework using industry-standard design patterns and best practices. It covers beginner to intermediate automation concepts, making it suitable for learning, portfolio projects, and interview preparation.

---

# Author

**Srinivas J G**

Automation Test Engineer (Aspiring)

- Java
- Selenium
- Cucumber
- TestNG
- Maven
- SQL
- Git & GitHub
