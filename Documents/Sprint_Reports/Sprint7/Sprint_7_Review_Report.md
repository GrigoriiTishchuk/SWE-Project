# Software Engineering Project 2 - Sprint 7 Review Report

## Sprint 7 Review – Edujournal (Project Testing, Functional and Non-functional Testing)

- **Project:** Edujournal – Teacher's Gradebook and Report Card System
- **Sprint Duration:** 18.11.2026 – 01.12.2026
- **Team Members:** Bayram Erdogan, Grigorii Tishchuk, Olena Petrova, Maria Kuznetsova
- **Scrum Master:** Bayram Erdogan

---

## 1. Sprint 7 Goal

The goal of Sprint 7 was to evaluate the overall quality, functionality, usability, and performance of the EduJournal application through comprehensive testing activities.

The sprint focused on preparing and executing functional and non-functional tests, validating the main application workflows, identifying and fixing defects, evaluating usability based on Nielsen's 10 Usability Heuristics, and conducting User Acceptance Testing (UAT).

Additional activities included unit testing, code coverage measurement, performance benchmarking, issue tracking, and documenting testing results to ensure that the application was stable and ready for final evaluation.

---

## 2. Sprint Outcome Summary

- Sprint 7 focused on comprehensive functional and non-functional testing of the EduJournal application to evaluate system stability, usability, performance, and overall software quality.
- A detailed Sprint 7 Test Plan was prepared, defining testing objectives, scope, resources, test environment, test approach, acceptance criteria, and functional test scenarios.
- Final unit testing was performed using Maven and JUnit. A total of 403 tests were executed with 0 failures, 0 errors, and 0 skipped tests. The Maven build completed successfully.
- Code coverage was measured using JaCoCo, achieving 95% instruction coverage and 87% branch coverage. The utility package achieved 100% instruction coverage and 99% branch coverage.
- Functional testing was performed across Admin, Teacher, and Student workflows, including authentication, role-based access control, grade calculations, report generation, profile management, and multilingual functionality.
- Eight functional defects (BT-01 to BT-08) were identified and fixed during functional testing, covering teacher management, course details, grade calculations, assessment editing, profile management, grade editing, and password reset functionality.
- A heuristic evaluation was conducted based on Nielsen's 10 Usability Heuristics. A total of 12 usability findings were identified, and seven were fixed during the sprint. The remaining five findings were documented with recommendations for future improvements.
- User Acceptance Testing (UAT) was conducted by four team members across ten test scenarios. Each team member evaluated all ten scenarios, resulting in 40 test executions. All 40 reported executions passed, achieving a 100% pass rate.
- Performance benchmarking was performed using JMH to measure the execution times of assessment addition, course addition, grade addition, login operations, student data loading, student list retrieval, and teacher list retrieval.
- The measured benchmark results showed average execution times ranging from 0.082 ms/op to 55.233 ms/op across the tested operations.
- Multilingual functionality was evaluated in English, Russian, Turkish, and Arabic. Arabic right-to-left layout and UTF-8 character handling were also verified.
- Functional and usability findings were documented, including their severity, status, and recommendations, providing a clear overview of resolved issues and remaining improvement opportunities.
- Overall, the reported testing activities confirmed that the main EduJournal workflows operated successfully during the sprint, while identified issues and recommendations were documented for further quality improvement.
- SonarQube analysis was performed to evaluate code quality, maintainability, code smells, bugs, and potential vulnerabilities.
- The Jenkins CI/CD pipeline completed successfully, confirming the automated build and test execution process.

---

## 3. Completed User Stories / Tasks

### 3.1 Test Planning

- Prepared the Sprint 7 Test Plan for the EduJournal application.
- Defined the testing objectives, scope, resources, test environment, and testing approach.
- Designed 21 functional test scenarios covering authentication, authorization, Admin, Teacher, and Student workflows.
- Defined entry and exit criteria for test execution.
- Prepared test documentation templates for defect tracking, execution results, and requirements traceability.
- Defined additional testing approaches for performance, reliability, security, and CI/CD verification.

### 3.2 Unit Testing and Code Coverage

- Executed the final automated test suite using Maven and JUnit.
- Completed 403 test executions with:
  - 0 failures
  - 0 errors
  - 0 skipped tests
- Verified that the Maven build completed successfully.
- Used JaCoCo to measure code coverage.
- Achieved the following coverage results:
  - Overall instruction coverage: 95%
  - Overall branch coverage: 87%
  - Utility package instruction coverage: 100%
  - Utility package branch coverage: 99%
- Added and reviewed tests for GeneratorUtil, GradeNormalizer, and InputValidator.
- Reviewed mapper, service, and DAO tests to improve test coverage and verify application behavior.
- Executed database-related DAO CRUD tests to validate data access operations.

<img src="../../screenshots/JaCoCo_Coverage_Report.png" width="600">

### 3.3 Functional Testing

- Tested the main application workflows for Admin, Teacher, and Student roles.
- Verified authentication, input validation, and role-based access restrictions.
- Tested student, teacher, course, and group management functionality.
- Verified assessment management and grade entry workflows.
- Tested weighted average calculations and incomplete-grade handling.
- Verified CSV and PDF report generation.
- Tested profile management and navigation.
- Verified localization in English, Russian, Turkish, and Arabic.
- Tested Arabic right-to-left layout, Unicode support, UTF-8 encoding, and language preference persistence.
- Documented functional test results and identified defects.


| ID    | Issue | Severity | Status | Assigned To | Evidence                                                  |
|-------|---|---|---|---|-----------------------------------------------------------|
| BT-01 | Teacher Phone Number Cannot Be Edited | Low | Fixed | Olena Petrova | <img src="../../screenshots/BT_01_fixed.png" width="200"> |
| BT-02 | Course Start and End Dates Not Displayed | Low | Fixed | Olena Petrova | <img src="../../screenshots/BT_02_fixed.png" width="200"> |
| BT-03 | Final grade column shows "–" with no explanation; invalid grade map size check causes calculation crash | Medium | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_03_fixed.png" width="200"> |
| BT-04 | Assessment position change is ignored when editing an existing assessment | Medium | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_04_fixed.png" width="200"> |
| BT-05 | No Cancel button available when editing Own Profile — user cannot discard changes | Low | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_05_fixed.png" width="200"> |
| BT-06 | No Cancel button available when editing grades in the Grades Tab — teacher cannot discard changes without saving | Low | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_06_fixed.png" width="200"> |
| BT-07 | After entering an invalid grade, the edit mode closes automatically — the teacher has to click Edit again to fix the value | Medium | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_07_fixed.png" width="200"> |
| BT-08 | Any user could reset any other user's password from the login screen without identity verification | Major (3) | Fixed | Maria Kuznetsova | <img src="../../screenshots/BT_08_fixed.png" width="200"> |

All defects were addressed, and their status was updated to Fixed in the issue tracking documentation.

### 3.4 Heuristic Evaluation

- Conducted a usability evaluation based on Nielsen's 10 Usability Heuristics.
- Evaluated 13 application screens covering Admin, Teacher, Student, and shared workflows.
- Identified and documented 12 usability findings.
- Assigned severity levels and recommendations to each finding.
- Fixed seven usability issues during Sprint 7:
  - HE-04: Stronger identity verification in the password reset workflow.
  - HE-07: Explanation of incomplete final grades.
  - HE-08: Assessment position update functionality.
  - HE-09: Cancel action for profile editing.
  - HE-10: Explanation of incomplete grades on student reports.
  - HE-11: Cancel action for grade editing.
  - HE-12: Improved validation error handling during grade editing.
- Documented the remaining five findings as open issues for future improvements.

### 3.5 User Acceptance Testing (UAT)

- Conducted User Acceptance Testing with four team members.
- Prepared ten test scenarios covering the main application features.
- Each team member evaluated all ten scenarios.
- Recorded 40 total test executions, with all 40 reported executions passing.
- Achieved a reported UAT pass rate of 100%.
- Covered weighted average calculation, gradebook reports, student report cards, localization, assessment management, grade management, role-based access control, validation feedback, report generation performance, and authentication.
- Recorded tester observations and usability recommendations during test execution.

### 3.6 Performance Benchmarking

- Conducted performance benchmarking using JMH.
- Measured the average execution time of important application operations.
- Evaluated assessment addition, course addition, grade addition, login operations, student data loading, student list retrieval, and teacher list retrieval.

The benchmark results are summarized below:

| Benchmark | Average Score (ms/op) | Error (ms/op) |
|---|---:|---:|
| Add Assessment | 0.137 | ± 0.080 |
| Add Course | 0.837 | ± 0.109 |
| Add Grade | 0.134 | ± 0.018 |
| Admin Login | 54.472 | ± 1.291 |
| Student Login | 54.982 | ± 3.435 |
| Teacher Login | 55.233 | ± 5.451 |
| Load Student Data | 0.137 | ± 0.005 |
| Student List | 1.227 | ± 0.105 |
| Teacher List | 0.082 | ± 0.003 |

- The measured average execution times ranged from 0.082 ms/op to 55.233 ms/op.
- Login operations showed similar average execution times across Admin, Student, and Teacher roles.
- The benchmark results were recorded as part of the Sprint 7 performance testing documentation.

### 3.7 SonarQube Analysis

- Conducted SonarQube analysis to evaluate code quality, maintainability, and technical debt.
- Reviewed SonarQube reports for code smells, bugs, vulnerabilities, and code coverage.

<img src="../../screenshots/SonarQube_Report.png" width="600">

### 3.8 CI/CD Pipeline Verification (Jenkins)

- Reviewed the Jenkins CI/CD pipeline configuration and execution.
- Examined the automated build process and pipeline execution results.
- Verified the execution status of the automated build and test stages.
- Reviewed the pipeline output to identify potential build or test execution issues.

**Jenkins Pipeline Execution Report:**

<img src="../../screenshots/Jenkins_Report.png"
alt="Jenkins CI/CD Pipeline Execution Report"
width="600">

### 3.9 Testing Documentation and Issue Tracking

- Documented functional test results and identified defects.
- Maintained an issue tracking table containing issue IDs, descriptions, severity levels, assigned team members, and resolution statuses.
- Updated all eight functional defect records (BT-01 to BT-08) to Fixed after implementing the corresponding corrections.
- Recorded heuristic evaluation findings, severity levels, and recommendations.
- Documented UAT results and tester observations.
- Recorded performance benchmark measurements.
- Distinguished resolved defects from remaining usability issues and future improvement recommendations.
- Prepared testing documentation to support final sprint evaluation and reporting.

### 3.10 Localization and Compatibility Testing

- Verified application localization across English, Russian, Turkish, and Arabic.
- Tested UTF-8 encoding and special character handling.
- Verified Arabic right-to-left layout behavior.
- Tested language switching and locale persistence.
- Confirmed that localized content was displayed correctly during the reported functional testing activities.

---

## 4. Sprint 7 Demo Summary

During the Sprint 7 Review, the team presented the results of the testing and quality assurance activities performed throughout the sprint.

The review focused on demonstrating the following:

- Execution of the automated test suite and successful Maven build.
- JaCoCo code coverage results.
- Main application workflows for Admin, Teacher, and Student roles.
- Corrections implemented for the eight functional defects.
- Usability improvements identified and implemented during the heuristic evaluation.
- UAT results and the overall test execution summary.
- JMH performance benchmark results for key application operations.
- Multilingual functionality, including Arabic right-to-left layout and UTF-8 support.
- SonarQube code quality analysis results, including maintainability, code smells, bugs, and vulnerability reports.
- Jenkins CI/CD pipeline execution and automated build verification results.

The team also reviewed the documented defects, usability findings, and recommendations for future improvements.

The review provided an overview of the application's tested functionality and the quality assurance work completed during Sprint 7.

---

## 5. What Went Well

- The prepared test plan provided a clear structure for functional and non-functional testing.
- Automated testing was successful, with all 403 tests passing and no failures or errors.
- Code coverage results provided useful insight into the application's test coverage.
- Functional testing helped identify issues, and all reported functional defects were fixed.
- Heuristic evaluation and UAT helped identify usability improvements and validate the main application workflows.
- Team collaboration supported parallel work on testing, issue tracking, performance evaluation, and documentation.

---

## 6. What Could Be Improved

- Additional automated tests could be added for JavaFX UI components to improve test coverage.
- Some usability issues identified during heuristic evaluation remain open and require further attention.
- More extensive performance testing with larger datasets would help validate system performance under realistic conditions.
- Test documentation and issue tracking could be further improved to make future testing activities easier to follow.

---

## 7. Daily Scrum (Stand-up Meetings)

The team held regular stand-up meetings to discuss sprint progress, coordinate testing activities, review identified issues, and plan necessary fixes. Team members shared updates on their tasks and discussed any blockers. Progress and task status were tracked through Trello and GitHub repositories.

---

## 8. Team Contributions

| Team Member Name | Assigned Tasks                                                                                                                                                                     | Time Spent (hrs) | In-class tasks |
| :--- |:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:----------------:| :---: |
| **Olena Petrova** | Perform Unit Testing, Perform Functional Testing, SonarQube Code Quality Analysis, Pr review                                                                                       |    20h 45 min    | Submitted |
| **Maria Kuznetsova** | Consolidated info and created final heuristic evaluation and UAT reports, fixed usability bugs, implemented role-specific dashboard backgrounds and password security improvements |    23h 30 min    | Submitted |
| **Bayram Erdogan**<br>*(Scrum Master)* | Sprint coordination, documentation, sprint reporting, backlog management.                                                                                                          |    18h 45 min    | Submitted |
| **Grigorii Tishchuk** | Jenkins CI/CD and Docker Deployment, SonarQube Code Quality Analysis                                                                                                               |    10h 30min     | Submitted |

## 9. Submission Summary

| Deliverable | Status |
| :--- | :--- |
| **Sprint 7 Review Report** | Submitted |
| **Sprint 7 Test Plan** | Submitted |
| **Unit Testing Results** | Submitted |
| **JaCoCo Code Coverage Report** | Submitted |
| **SonarQube Analysis Report** | Submitted |
| **Jenkins CI/CD Pipeline Report** | Submitted |
| **Functional Testing Report** | Submitted |
| **Bug and Issue Tracking Table** | Submitted |
| **Heuristic Evaluation Report** | Submitted |
| **User Acceptance Testing (UAT) Report** | Submitted |
| **Performance Benchmark Results (JMH)** | Submitted |
| **Product/Sprint Backlog Update (Trello)** | Updated |
| **GitHub Repository Update** | Updated |