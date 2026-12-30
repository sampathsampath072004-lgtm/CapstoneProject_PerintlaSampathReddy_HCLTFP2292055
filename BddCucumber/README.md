\# BDD Cucumber – OrangeHRM Automation Testing



\## 1. Project Overview



This project demonstrates Behaviour-Driven Development (BDD) using Cucumber and Selenium WebDriver for web application automation testing.



The project focuses on writing test scenarios in a business-readable format using Gherkin syntax and connecting those scenarios with Java automation code through step definitions.



OrangeHRM is the application identified for the automation project.



\## 2. Project Objectives



\- Understand Behaviour-Driven Development.

\- Learn Cucumber framework implementation.

\- Write test scenarios using Gherkin syntax.

\- Automate web application scenarios using Selenium WebDriver.

\- Understand feature files and step definitions.

\- Implement reusable test setup and teardown using hooks.

\- Organize automation scenarios using a BDD approach.



\## 3. Technologies Used



| Technology | Purpose |

|---|---|

| Java | Programming language |

| Selenium WebDriver | Browser automation |

| Cucumber | BDD testing framework |

| Gherkin | Writing test scenarios |

| JUnit or TestNG | Test execution, depending on configuration |

| Maven | Dependency management |

| Eclipse IDE | Development environment |

| OrangeHRM | Target application |



\## 4. Concepts Implemented



\### A. Behaviour-Driven Development (BDD)



BDD is a software development and testing approach that describes application behaviour using understandable scenarios.



It helps connect business requirements with automated test cases.



\### B. Gherkin Syntax



Gherkin is used to write feature files in a readable format.



Important keywords:



| Keyword | Purpose |

|---|---|

| Feature | Describes the application functionality |

| Scenario | Defines a test scenario |

| Given | Defines the initial condition |

| When | Defines the user action |

| Then | Defines the expected result |

| And | Adds another condition or action |

| But | Adds an exception or contrasting condition |



\### C. Feature Files



Feature files contain test scenarios written using Gherkin syntax.



Example:



```gherkin

Feature: OrangeHRM Login



Scenario: Verify login functionality



Given User is on the OrangeHRM login page

When User enters valid credentials

And User clicks the login button

Then User should be redirected to the dashboard

```



\### D. Step Definitions



Step definition classes contain Java methods corresponding to the steps written in feature files.



They connect readable scenarios with Selenium WebDriver operations.



\### E. Hooks



Cucumber hooks are used to execute setup and teardown operations.



Important annotations:



\- `@Before` – Executes before a scenario.

\- `@After` – Executes after a scenario.



Typical responsibilities:



\- Browser initialization.

\- WebDriver setup.

\- Browser cleanup.

\- Resource management.



\### F. Test Runner



The runner class is responsible for configuring and executing Cucumber feature files.



\## 5. Implementation Steps



\### Step 1: Create a Maven Project



Create a Java Maven project in Eclipse IDE.



\### Step 2: Add Dependencies



Configure the required Cucumber, Selenium WebDriver, and test runner dependencies in `pom.xml`.



\### Step 3: Create Feature Files



Create feature files and define test scenarios using Gherkin syntax.



\### Step 4: Create Step Definition Classes



Implement Java methods corresponding to the Gherkin steps.



\### Step 5: Implement Hooks



Create hook methods to initialize and close the browser.



\### Step 6: Configure the Test Runner



Configure the runner class to execute the required feature files.



\### Step 7: Execute Scenarios



Run the Cucumber test runner and observe the scenario execution results.



\## 6. Execution Workflow



```text

Feature File

&#x20;    |

&#x20;    v

Gherkin Scenarios

&#x20;    |

&#x20;    v

Step Definitions

&#x20;    |

&#x20;    v

Selenium WebDriver

&#x20;    |

&#x20;    v

OrangeHRM Application

&#x20;    |

&#x20;    v

Scenario Execution Results

```



\## 7. Expected Outcomes



\- Understand BDD testing methodology.

\- Write readable test scenarios using Gherkin.

\- Connect feature files with Java step definitions.

\- Automate application workflows using Selenium.

\- Manage browser setup and cleanup using hooks.

\- Execute scenarios using a Cucumber runner.



\## 8. Advantages



\- Business-readable test scenarios.

\- Better collaboration between technical and non-technical teams.

\- Reusable step definitions.

\- Organized test scenarios.

\- Improved test maintainability.



\## 9. Conclusion



This project demonstrates the application of Behaviour-Driven Development using Cucumber, Gherkin, and Selenium WebDriver. It provides practical experience in creating readable and maintainable automated test scenarios for web applications.

