 SauceDemo QA Project

Final QA project for the SauceDemo website (manual testing + UI automation).

Tools

- Java, Selenium WebDriver, TestNG, Maven (POM)
- Apache POI (Excel data)
- WebDriverManager
- Excel (manual test cases and bug reports)

 Project structure

- src/test/java/Base - WebDriver setup and base methods
- src/test/java/Pages - Page Object classes
- src/test/java/Tests - Automated tests (`LoginTest`, `InventoryTest`, `ProductDetailsTest`, `CartTest`, `CartCombinationsTest`, `CheckoutTest`, `SideBarTest`, `SecurityAndSpecialUsersTest`, `LogoutTest`)
- testng.xml - TestNG suite configuration
- SauceDemo_Test_Cases.xlsx - 75 manual test cases (67 Passed, 8 Failed)
- SauceDemo_Bug_Reports.xlsx - 16 bug reports (`BUG-01` to `BUG-16`)
- pom.xml - Maven dependencies

 What is covered

- Login and logout (all user types, invalid credentials, locked out user, empty fields)
- Inventory sorting (name and price) and product details pages
- Cart actions, cart persistence on refresh, and price totals for product combinations
- Checkout flow, form validation, and empty cart checkout bug
- Sidebar links, Reset App State, direct URL access without login, and browser Back button checks

 How to run

1. Clone the repo:
   bash
   git clone https://github.com/nristovic36-stack/Final-project
2. Open the project in IntelliJ IDEA as a Maven project and wait for pom.xml dependencies to download.
3. Run `testng.xml` or execute mvn test in terminal.
