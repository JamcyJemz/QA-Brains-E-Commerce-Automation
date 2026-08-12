# QA Brains E-Commerce Automation Framework

## 📌 Project Overview

This project is a Selenium-based automation testing framework developed for the **QA Brains E-Commerce Practice Application**.

The framework is designed using **Java, Selenium WebDriver, TestNG, Maven, and Page Object Model (POM)** principles.

The project covers functional testing, data-driven testing, validation of major e-commerce modules, and complete end-to-end user workflows.

---

## 🎯 Project Objectives

The main objectives of this automation project are:

- Automate major functional modules of the e-commerce application.
- Validate application functionality from an end-user perspective.
- Implement reusable Page Object Model classes.
- Implement explicit waits for reliable test execution.
- Perform data-driven login testing using Excel.
- Validate checkout and order completion workflows.
- Implement comprehensive end-to-end test scenarios.
- Generate TestNG execution reports.
- Maintain a scalable and reusable automation framework.

---

## 🛠️ Technologies & Tools

| Technology / Tool | Usage |
|---|---|
| Java | Programming Language |
| Selenium WebDriver | Web UI Automation |
| TestNG | Test Execution & Assertions |
| Maven | Build & Dependency Management |
| Apache POI | Excel Data Handling |
| Page Object Model | Framework Design Pattern |
| ChromeDriver | Browser Automation |
| Eclipse | Development IDE |
| Git | Version Control |
| GitHub | Source Code Repository |

---

## 🏗️ Framework Architecture

The framework follows the **Page Object Model (POM)** design pattern.

```text
QA_Brains_Automation
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.qabrains
│   │           ├── base
│   │           │   └── BaseClass.java
│   │           │
│   │           ├── page
│   │           │   ├── CartPage.java
│   │           │   ├── CheckoutCompletePage.java
│   │           │   ├── CheckoutInformationPage.java
│   │           │   ├── CheckoutOverviewPage.java
│   │           │   ├── FooterPage.java
│   │           │   ├── HeaderPage.java
│   │           │   ├── HomePage.java
│   │           │   ├── LoginPage.java
│   │           │   ├── LogoutPage.java
│   │           │   └── ProductDetailsPage.java
│   │           │
│   │           └── utils
│   │               ├── BrowserUtils.java
│   │               ├── ConfigReader.java
│   │               ├── ExcelUtils.java
│   │               └── WaitUtils.java
│   │
│   └── test
│       ├── java
│       │   └── com.qabrains
│       │       ├── dataprovider
│       │       └── tests
│       │
│       └── resources
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md


## 📊 Final Test Execution Summary

The complete TestNG automation suite was executed successfully.

| Metric | Result |
|---|---:|
| Total Test Cases | 190 |
| Passed | 172 |
| Failed | 18 |
| Skipped | 0 |
| Pass Rate | 90.53% |

### Test Coverage

The automation suite covers the following areas:

- URL Validation
- Security
- Header
- Footer
- Login
- Data-Driven Login
- Home Page
- Product Details
- Wishlist
- Cart Management
- Checkout
- Checkout Overview
- Checkout Complete
- Logout
- End-to-End Testing

### Execution Result

The complete suite was executed using TestNG through the configured
`testng.xml` suite.

The execution produced **172 passed tests, 18 failed tests, and 0 skipped tests**.
The failed scenarios were reviewed against the expected application behavior
and documented as part of the testing process.