# AlmaShines Sign Up Automation Assignment

## Project Overview

This project automates the AlmaShines Sign Up flow using Selenium WebDriver, Java, TestNG, and Maven.

### Application Under Test

https://www.almashines.com/dtc/account

The automation covers the major Sign Up journey including:

* Email Validation
* Registration Validation
* Role Details Validation
* End-to-End Sign Up Flow

---

## Automation Framework

This project follows a Selenium Automation Framework based on the Page Object Model (POM) design pattern.

### Tech Stack

* Java 17
* Selenium WebDriver 4
* TestNG
* Maven
* WebDriverManager

### Framework Design

#### Base Layer

**BaseTest.java**

Responsibilities:

* Browser initialization
* Driver setup
* Browser teardown

#### Page Layer

* EmailPage.java
* RegistrationPage.java
* RoleDetailsPage.java

Responsibilities:

* Store page locators
* Implement page actions
* Improve code reusability

#### Test Layer

* EmailFlowTest.java
* RegistrationValidationTest.java
* RoleDetailsValidationTest.java

Responsibilities:

* Test execution
* Assertions
* Validation of application behavior

---

## Automated Test Scenarios

### Email Validation

* Verify user can enter a valid email
* Verify email field functionality
* Verify new user registration flow

### Registration Validation

* Verify valid registration
* Verify mandatory fields
* Verify password confirmation validation
* Verify password validation

### Role Details Validation

* Verify valid role details submission
* Verify Graduation Year mandatory validation
* Verify Joining Year selection
* Verify Role selection
* Verify Terms and Consent acceptance

---

## OTP Handling

OTP verification is part of the Sign Up flow.

Since OTPs are dynamically generated and delivered to the registered email address, OTP entry was handled manually during test execution.

Automation pauses after clicking Sign Up and resumes after successful OTP verification.

### Future Enhancements

* Gmail API Integration
* JavaMail API Integration
* Fully automated OTP retrieval and verification

---

## Project Structure

AlmaShinesAssignment

├── src/test/java

│   ├── base

│   │   └── BaseTest.java

│   ├── page

│   │   ├── EmailPage.java

│   │   ├── RegistrationPage.java

│   │   └── RoleDetailsPage.java

│   └── tests

│       ├── EmailFlowTest.java

│       ├── RegistrationValidationTest.java

│       └── RoleDetailsValidationTest.java

├── pom.xml

└── README.md

---

## How To Run

### Prerequisites

* Java 17
* Eclipse IDE
* Maven
* Chrome Browser

### Maven Dependencies Used

* Selenium WebDriver 4.21.0
* TestNG 7.10.2
* WebDriverManager 5.8.0

Ensure all Maven dependencies are downloaded successfully before executing the test suite.

### Execution Steps

1. Clone the repository.
2. Import the project as a Maven Project in Eclipse.
3. Update Maven Dependencies.
4. Run testng.xml as a TestNG Suite.
5. Complete OTP verification manually when prompted.
6. Automation will continue after OTP verification.

---

## Framework Features

* Page Object Model (POM)
* Explicit Waits
* Reusable Page Methods
* Scalable Framework Design
* TestNG Assertions
* Maven Dependency Management
* WebDriverManager Integration

---

## Known Limitations

* OTP retrieval is not automated.
* Google Sign Up is out of scope.
* Facebook Sign Up is out of scope.
* Login functionality is out of scope.
* Forgot Password functionality is out of scope.


