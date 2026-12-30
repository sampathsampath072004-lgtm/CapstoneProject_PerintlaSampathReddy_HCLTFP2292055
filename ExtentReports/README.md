\# Extent Reports – Selenium TestNG Integration



\## 1. Project Overview



This project demonstrates the integration of Extent Reports with TestNG to generate detailed and interactive HTML test execution reports.



Extent Reports is a reporting library used in automation testing to provide information about test execution results, including passed, failed, and skipped test cases.



The project uses TestNG listeners to capture test execution events and update the reporting system automatically.



\## 2. Project Objectives



\- Understand the Extent Reports reporting library.

\- Integrate Extent Reports with TestNG.

\- Implement TestNG ITestListener.

\- Capture test execution events.

\- Generate HTML execution reports.

\- Display test execution status.

\- Improve test result analysis and reporting.



\## 3. Technologies Used



| Technology | Purpose |

|---|---|

| Java | Programming language |

| Selenium WebDriver | Browser automation, if integrated |

| TestNG | Test execution framework |

| Extent Reports | HTML reporting |

| Maven | Dependency management, if configured |

| Eclipse IDE | Development environment |



\## 4. Concepts Implemented



\### A. ExtentReports



ExtentReports is responsible for managing and generating test execution reports.



It provides:



\- Report initialization.

\- Test creation.

\- Test status logging.

\- HTML report generation.



\### B. ExtentTest



ExtentTest represents an individual test case in the report.



It is used to record:



\- Test case information.

\- Passed test status.

\- Failed test status.

\- Skipped test status.

\- Execution details.



\### C. TestNG ITestListener



ITestListener is a TestNG listener interface used to monitor test execution events.



Important listener methods:



| Method | Purpose |

|---|---|

| onStart() | Invoked when a test context starts |

| onTestStart() | Invoked when a test method starts |

| onTestSuccess() | Invoked when a test passes |

| onTestFailure() | Invoked when a test fails |

| onTestSkipped() | Invoked when a test is skipped |

| onFinish() | Invoked when the test context finishes |



\### D. Report Generation



The reporting process includes:



1\. Initializing ExtentReports.

2\. Creating ExtentTest objects.

3\. Capturing TestNG execution events.

4\. Logging test results.

5\. Flushing the report to generate the HTML output.



\## 5. Implementation Steps



\### Step 1: Create a Java Project



Create the Java project in Eclipse IDE.



\### Step 2: Add Dependencies



Configure the required TestNG and Extent Reports dependencies.



\### Step 3: Create a Listener Class



Create a Java class implementing `ITestListener`.



\### Step 4: Implement Listener Methods



Override the required listener methods to capture test execution events.



\### Step 5: Initialize ExtentReports



Create and configure the ExtentReports instance.



\### Step 6: Create ExtentTest Objects



Create individual test entries to record execution results.



\### Step 7: Log Test Results



Capture successful, failed, and skipped test execution events.



\### Step 8: Generate the HTML Report



Use the `flush()` method to write the report to the configured output location.



\## 6. Execution Workflow



```text

TestNG Test Execution

&#x20;       |

&#x20;       v

ITestListener

&#x20;       |

&#x20;       v

Capture Test Events

&#x20;       |

&#x20;       v

ExtentReports

&#x20;       |

&#x20;       v

ExtentTest

&#x20;       |

&#x20;       v

Log Execution Results

&#x20;       |

&#x20;       v

Generate HTML Report

```



\## 7. Expected Outcomes



\- Understand TestNG listener implementation.

\- Generate structured HTML test reports.

\- Track passed, failed, and skipped test cases.

\- Improve visibility into automation execution.

\- Understand integration between TestNG and Extent Reports.



\## 8. Advantages



\- Detailed test execution reporting.

\- Centralized test result information.

\- Better debugging support.

\- Improved visibility of test failures.

\- Easy access to execution summaries.



\## 9. Conclusion



This project demonstrates how Extent Reports can be integrated with TestNG listeners to generate detailed HTML reports and monitor automation test execution results.

