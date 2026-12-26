Final QA Project - SauceDemo E-Commerce Application

End-to-end QA testing project for the SauceDemo web application, combining manual testing, defect reporting, and automated UI testing.

Project Overview

• Manual Testing: 75 Test Cases (SauceDemo_Test_Cases.xlsx) covering Login, Inventory, Cart, and Checkout flows

• Defect Reporting: 19 Detailed Bug Reports (SauceDemo_Bug_Reports.xlsx) across standard and demo user accounts

• UI Automation: Automated regression & functional test suite built with Java, Selenium WebDriver, TestNG, and Maven

Project Structure

• src/test/java/ – Automated test scripts (Selenium + TestNG)

• screenshots/ – Test execution evidence & screenshots

• SauceDemo_Test_Cases.xlsx – 75 manual test cases with execution status

• SauceDemo_Bug_Reports.xlsx – 16 documented bug reports

• pom.xml – Maven dependencies & build configuration

• testng.xml – TestNG suite execution configuration

How to Run Automated Tests

1. Clone the repository: git clone https://github.com/nristovic36-stack/Final-project.git
   
2. Open the project in IntelliJ IDEA as a Maven project.
   
3. Run testng.xml (Right-click -> Run 'testng.xml') or execute mvn test in the terminal.
