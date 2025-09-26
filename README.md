# LuftbornTechnicalTest
This repository contains automation tasks for **Web Testing** and **API Testing**.

---

## Project Structure

LuftbornTechnicalTest/
│
├── T2-EbayAutomation/ # Selenium Web Automation for eBay search and filter
│ ├── src/
│ │ ├── main/java/
│ │ │ ├── config/ # Configuration classes (e.g., ConfigReader)
│ │ │ ├── factory/ # WebDriver factory
│ │ │ └── pages/ # Page Object Model classes
│ │ └── test/java/ # Step definitions and test runners
│ ├── resources/
│ │ └── testdata.json # Test data for automation
│ └── pom.xml # Maven project file
│
├── CompressedFiles/ # Any compressed files related to the project
├── Videos/ # Video demos or recordings
└── README.md # Project documentation (this file)


---

## Task 1: Web Automation (eBay)

### Objective
- Search for "Mazda" on eBay.
- Apply the filter **Condition -> New**.
- Print the number of search results before and after applying the filter.

### Key Features
- Uses **Selenium WebDriver** with **Page Object Model**.
- Uses **Cucumber BDD** for feature files.
- Reads test data from `testdata.json`.
- Clean, maintainable, high-performance code.
- Logger integrated to track steps execution.

### Example Feature Steps
```gherkin
Feature: eBay Search and Apply Filters

Scenario: Search for Mazda and apply Condition -> New filter
    Given I navigate to "ebay website"
    When I search for search_mazda
    Then search results should be displayed
    And I print the number of obtained search results
    When I apply the Condition New filter
    Then I print the number of search results after applying Condition New filter

Task 2: API Testing
Objective

Test endpoints from Reqres
:

GET https://reqres.in/api/users?page=2

Validate the response body and status code.

POST https://reqres.in/api/users

Create a dummy user and validate the response code.


Exportable Postman Collection (.json) with all requests and tests.

Optional Postman Environment (.json) if environment variables are used.

Example Tests in Postman

GET /users?page=2

Status code: 200

Body contains page, per_page, data array.

POST /users

Status code: 201

Body contains the created name and job.

Notes

Make sure to install dependencies for Java Selenium automation using Maven:

mvn clean install


ChromeDriver should match your local Chrome version.

Run Cucumber tests using the Runner class in T2-EbayAutomation.

Author
HosamAldin Mohamed
