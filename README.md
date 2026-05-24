# Selenium UI Automation Project

## Project Overview
This project automates testing of the SauceDemo website using Selenium WebDriver, Java, TestNG, and Maven following the Page Object Model (POM) design pattern.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- Maven
- WebDriverManager
- Page Object Model (POM)

## Project Features

### Login Module
- Valid Login Test
- Invalid Login Test

### Product Module
- Verify products are displayed

### Cart Module
- Verify Add to Cart functionality

### Logout Module
- Verify Logout functionality

### Utilities
- Screenshot Capture Utility

## Project Structure

src/test/java

base/
- BaseTest.java

pages/
- LoginPage.java

ui/
- LoginTest.java

utils/
- DriverFactory.java
- ConfigReader.java
- ScreenshotUtils.java

src/test/resources
- config.properties

Project Files
- pom.xml
- testng.xml

## Test Cases Covered

1. Verify successful login
2. Verify invalid login functionality
3. Verify products page is displayed
4. Verify add-to-cart functionality
5. Verify logout functionality

## How to Run the Project

1. Clone repository

```bash
git clone https://github.com/Harshitadubey11/testmu-sdet2-harshita.git
```

2. Import project into Eclipse

3. Update Maven dependencies

4. Run test suite

Right Click → testng.xml → Run As → TestNG Suite

## Test Result

Total Tests: 5

Passed: 5  
Failed: 0  
Skipped: 0

## Author

Harshita Dubey
