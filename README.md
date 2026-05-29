# CaseKaro Playwright Automation Framework

## Project Overview

This project is an end-to-end ecommerce automation framework built using:

- Java
- Playwright
- Cucumber BDD
- Maven

The framework automates the CaseKaro website and validates multiple material variants for the same mobile case product.

---

# Tech Stack

| Technology | Usage |
|---|---|
| Java 17 | Programming Language |
| Playwright | Browser Automation |
| Cucumber | BDD Framework |
| Maven | Dependency Management |
| JUnit | Test Execution |

---

# Project Structure

```text
casekaro-complete-framework
│
├── src
│   ├── test
│   │   ├── java
│   │   │   ├── pages
│   │   │   ├── runners
│   │   │   ├── stepdefinitions
│   │   │   └── utils
│   │   │
│   │   └── resources
│   │       └── features
│   │
├── pom.xml
└── README.md
```

---

# Test Scenario Covered

## Scenario: Validate all material variants

### Steps Automated

1. Open CaseKaro website
2. Navigate to Mobile Covers
3. Search for iPhone 16 Pro
4. Select iPhone 16 Pro products
5. Select first visible product
6. Add Hard material variant
7. Add Glass material variant
8. Add Soft material variant
9. Open cart
10. Validate all 3 materials are added
11. Print product details in console

---

# Validations Performed

The framework validates:

- Product search functionality
- Product selection flow
- Add to cart functionality
- Multiple material variant handling
- Cart item visibility
- Product details extraction

---

# Product Details Printed

The automation extracts and prints:

- Product Name
- Material Type
- Price
- Product Link

Example:

```text
===== PRODUCT DETAILS =====

Product : FRIENDS iPhone 16 Pro Back Cover
Material: Soft
Price   : ₹149
Link    : https://casekaro.com/...
```

---

# How To Run The Project

## Prerequisites

Install:

- Java 17+
- Maven
- Node.js

---

## Install Playwright Browsers

```bash
mvn exec:java -e -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install"
```

---

## Execute Tests

```bash
mvn clean test
```

---

# Reports

After execution, reports are generated inside:

```text
target/
```

Cucumber HTML report:

```text
target/cucumber-report.html
```


# Key Challenges Solved

- Dynamic Shopify locators
- Hidden DOM elements
- Dynamic cart updates
- Variant selection handling
- Stable Playwright interactions
- Real-time ecommerce validations

---

# Improvements Possible

Future enhancements:

- Extent Reports
- Screenshots on failure
- Parallel execution
- CI/CD integration
- Docker support
- Data-driven testing
- Page Object Model refinement

---

# Final Result

The framework successfully performs real end-to-end automation on the live CaseKaro ecommerce website using Playwright with Java and Cucumber.

