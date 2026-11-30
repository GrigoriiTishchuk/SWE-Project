# EduJournal - Teacher's Gradebook and Report Card System

A Java-based desktop application that helps teachers manage student academic records - recording marks, calculating averages and weighted grades, and generating report cards - instead of doing it manually on paper or in scattered tools. Teachers enter and manage grades, admins manage courses and accounts, and students can view (but not edit) their own grades and report cards.

Course: Software Engineering Project 1 (SEP1) · Team: **Lucky7**

---

## Demo

[![Demo – click to watch](https://img.shields.io/badge/▶%20Watch%20Demo-blue?style=for-the-badge)](https://github.com/user-attachments/assets/76eb1713-3c7f-47b5-8c9c-df7d5a7a4d88)

---

## 1. Project Overview & Objectives

### Vision Statement

Our goal is to make managing student grades and academic performance easier for teachers. We want to create a reliable tool that handles grade calculations and report card creation automatically. In this way, teachers can spend less time on manual tasks and calculations and more time focusing on their students and their learning.

### Goals

- Deliver a fully functional product within the project timeline
- Reduce the time teachers spend calculating grades manually
- Reduce mistakes when calculating student averages and weighted averages
- Make it easier for teachers to enter and manage student grades
- Allow teachers to create accurate report cards more easily
- Provide a simple and user-friendly interface for managing student records
- Keep student and grade information organized in a reliable database

### Key Features

- Add and manage student information
- Enter grades for assignments, exams, and projects
- Automatically calculate student averages
- Calculate weighted averages for different types of assessments
- Store and manage student and grade information
- Create report cards based on student grades and performance
- Display student grades and academic results in an organized way
- Provide feedback / comments

### UI Localization (Multi-language Support)

EduJournal supports full multilingual user interface (UI) to accommodate diverse users. Static texts, labels, buttons, tables, and messages are externalized using Java `ResourceBundle` mechanism.

- **Supported Languages (4):**
    - 🇬🇧 English (`en_US`) — Default
    - 🇷🇺 Russian (`ru_RU`) — Cyrillic support
    - 🇹🇷 Turkish (`tr_TR`)
    - 🇸🇦 Arabic (`ar_SA`) — Full Right-to-Left (RTL) layout orientation support via JavaFX `NodeOrientation`
- **Dynamic Language Switcher:** Users can seamlessly switch languages on-the-fly directly from the GUI using the integrated header `ComboBox` selector without needing to restart the application.

### Database Localization

EduJournal stores all data using `utf8mb4` character encoding, supporting any Unicode script — Cyrillic, Arabic, Turkish, and Latin. System-defined labels (assessment types and role names) are translated using dedicated database tables and read at runtime for the active language.

- **Encoding:** All tables use `utf8mb4` with `utf8mb4_unicode_ci` collation
- **Locale persistence:** `preferred_locale` column in the `users` table — language restored automatically on login
- **Assessment type names** *(translation table approach)*: `assessment_type_translation(type_key, lang, name)` — localized names for Exam, Homework, Project, etc., with English fallback
- **Role labels** *(row approach)*: `role_translation(role_key, lang, label)` — localized Teacher, Student, Admin labels read from DB in the top bar and profile page

### Diagrams

- [Use Case Diagram](Documents/Diagrams/Use-Case-Diagram-Updated.png)
- [ER Diagram](Documents/Diagrams/ER-diagram-Updated.png)
- [Relational Model](Documents/Diagrams/db_relational_model_Updated.png)
- [Class Diagram](Documents/Diagrams/ClassDiagram_Edujournal.png)
- [Package Diagram](Documents/Diagrams/PackageDiagram_Edujournal.png)
- [Sequence Diagram](Documents/Diagrams/SequenceDiagram_Edujournal.png)

### Definition of Success

The project will be successful if the gradebook system is completed on time, meets requirements, calculates grades accurately, and offers a reliable, user-friendly solution for teachers.

---

## 2. Technology Stack & Dependencies

#### Development
- Java Development Kit (JDK) 21
- JavaFX 21 - desktop user interface
- IntelliJ IDEA - IDE
- Maven 3.x - build management

#### Database
- MariaDB - data storage
- MariaDB Java Client 3.5.1
- JPA / Hibernate ORM 6.6.1 - data access

#### Testing
- JUnit Jupiter 5.14.0 - unit testing
- Mockito 5.11.0 - mocking
- TestFX 4.0.16 - JavaFX UI testing
- JMH 1.37 - performance benchmarking
- JaCoCo 0.8.12 - code coverage

#### DevOps
- Jenkins - CI/CD pipeline
- Docker - containerization (MariaDB and application image)
- Kubernetes - orchestration (deploying the MariaDB container)
- SonarQube - static code analysis and code quality monitoring

#### Other Tools & Libraries
- GitHub - version control
- Trello - sprint planning and task management
- Discord - team communication
- jBCrypt 0.4 - password hashing
- OpenPDF 1.3.43 - PDF report export
- Figma - UI design and prototyping

### Why We Chose These Technologies

- **JavaFX** - the whole team codes in one language, no switching between frontend and backend languages.
- **MariaDB** - a reliable relational database, good fit for structured data like students, grades, and courses.
- **JPA (Hibernate)** - lets us work with Java classes instead of writing raw SQL by hand, which means less repetitive code and fewer manual query mistakes.
- **Docker** - packages MariaDB the same way for every team member, so nobody has database setup problems on their own machine.
- **Kubernetes** - deploys that Docker container.
- **Jenkins** - automates building and testing the project on every change, catching mistakes earlier.
- **JUnit** - lets us test grade calculations and other logic automatically, instead of checking everything by hand.
- **Git / GitHub** - standard, reliable version control; lets the whole team work on the code without overwriting each other's work.
- **Trello** - simple visual board for tracking sprint tasks and progress.
- **Discord** - our team's main channel for daily communication and quick questions.
- **jBCrypt** - securely hashes passwords so raw passwords are never stored in the database.
- **Maven** - manages our project's dependencies and build process automatically.
- **Figma** - lets us design and prototype the user interface before coding, so we can plan the layout and flow of the application.

---

## 3. Design & Development Methodology

### Architecture

The application follows a **Layered MVC Architecture**:

| Layer | Technology | Responsibility |
|---|---|---|
| View | JavaFX / FXML | UI screens for each user role (teacher, student, admin) |
| Controller | JavaFX Controllers | Handle user interactions, coordinate view and service layers |
| Service / DAO | JPA / Hibernate | Business logic and database access via entity repositories |
| Database | MariaDB | Persistent storage of users, courses, assessments, and grades |

### Database Design

The relational schema covers users (teachers, students, admins), courses, assessments, and grades:

- [ER Diagram](Documents/Diagrams/ER-diagram-Updated.png)
- [Relational Model](Documents/Diagrams/db_relational_model_Updated.png)
- [Database Tables](Documents/Diagrams/DB_TABLES.png)
- [CRUD Operations](Documents/Diagrams/DB_CRUD_operations.png)

For setup and connection configuration, see [DatabaseConfiguration.md](Documents/Diagrams/DatabaseConfiguration.md).

### Development Process

The project follows **Agile Scrum** over 8 weeks, divided into 4 sprints of 2 weeks each. Trello is used to plan tasks, track progress, and manage sprint activities. Each sprint produces a planning report and a review report (linked in the Sprint History section below).

| Sprint | Focus |
|---|---|
| Sprint 1 | Requirement and Planning |
| Sprint 2 | Design and Core Development |
| Sprint 3 | Feature Implementation and Testing |
| Sprint 4 | Finalization and Presentation |

---

## 4. Functional Testing

### Testing Approach

The project uses a combination of automated unit tests, UI tests, and performance benchmarks:

| Tool | Purpose | What is tested |
|---|---|---|
| JUnit 5 | Unit testing | Grade calculation logic, weighted averages, user authentication, CRUD operations |
| Mockito | Mocking | Isolates business logic from database dependencies in unit tests |
| TestFX | UI testing | Automated JavaFX UI interactions |
| JMH | Performance benchmarks | Login, student/course/grade addition, data retrieval throughput |
| JaCoCo | Code coverage | Reports coverage across all non-view classes |

### Running Tests

Run unit tests:

```bash
mvn test
```

Generate the JaCoCo code coverage report:

```bash
mvn clean verify
```

The coverage report is generated in `public_html/`.

Run performance benchmarks:

```bash
mvn clean verify -Pperformance
```

Performance test results are saved in `performance-results/`.

### Coverage Report

[JaCoCo Code Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

---

## 5. Setup & Execution Instructions

### Prerequisites

- Java 21
- Maven
- MariaDB
- Git
- Docker (optional, for containerized run)
- Xming or VcXsrv (Windows only, required for Docker GUI — start XLaunch before running the container)
- XQuartz (macOS only, required for Docker GUI — start XQuartz before running the container)


### Steps

**1.** Clone the repository

```bash
git clone https://github.com/GrigoriiTishchuk/SWE-Project.git
cd SWE-Project
```

**2.** Set up the database

Make sure MariaDB is installed and running. For detailed configuration and initialization steps, see:
- [DatabaseConfiguration.md](Documents/Diagrams/DatabaseConfiguration.md)
- [DatabaseTest.md](Documents/Diagrams/DatabaseTest.md)

**3.** Run the application

```bash
mvn javafx:run
```

### Run with Docker

Pull the Docker image from Docker Hub:

```bash
docker pull gregtish/edujournal-frontend:latest
```

Make sure the MariaDB container (`edujournal-db`) is running first, then run the application container:

```bash
docker run --rm -e DISPLAY=host.docker.internal:0.0 --network container:edujournal-db -v ".env.docker:/app/.env" --entrypoint sh gregtish/edujournal-frontend:latest -c "java -cp /app/target/edujournal-frontend-0.1.0.jar com.edujournal.Launcher"
```

[DockerHub Repository](https://hub.docker.com/r/gregtish/edujournal-frontend)

### Language Selection
Upon launching the application, you can choose your preferred language (**English, Russian, Turkish, or Arabic**) instantly using the language selection dropdown located at the top of the main window. For Arabic, the application layout automatically adjusts to Right-to-Left (RTL) mode.



---

## Sprint History

### Sprint 1 - Requirement and Planning

Focus: understanding the project and planning the work for upcoming sprints.

- Project requirements analyzed and gathered
- User stories and product backlog created in Trello
- Project vision defined
- Project plan created
- Key UI design elements created
- Database structure designed

🔗 [Sprint 1 Planning](Documents/Sprint_Reports/Sprint1/Sprint_1_Planning_report.md)
🔗 [Sprint 1 Review](Documents/Sprint_Reports/Sprint1/Sprint_1_Review_Report.md)

---

### Sprint 2 - Design and Core Development

- Designed and implemented database schema (MariaDB tables, CRUD operations)
- Developed initial JavaFX UI views referencing Figma designs
- Set up JPA entities and connected to MariaDB
- Wrote JUnit unit tests for key backend functions
- Configured JaCoCo code coverage reporting and published report

🔗 [Sprint 2 Planning](Documents/Sprint_Reports/Sprint2/Sprint_2_Planning_Report.md)
🔗 [Sprint 2 Review](Documents/Sprint_Reports/Sprint2/Sprint_2_Review_Report.md)
🔗 [JaCoCo Code Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

---

### Sprint 3 - CI/CD Integration, Feature Extension, Basic Docker Image, and Testing

- Implement student and grade management features
- Complete grade calculation logic
- Implement report card generation
- Perform unit testing using JUnit
- Integrated Jenkins CI/CD pipeline (checkout, Maven build, JUnit tests, JaCoCo coverage report)
- Created and tested a local Docker image of the project
- Extended unit test suite with JaCoCo code coverage reporting
- User authentication with input validation and jBCrypt password hashing
- Admin reporting and analytics dashboard
- CSV and PDF export for gradebook and course report

🔗 [Sprint 3 Planning](Documents/Sprint_Reports/Sprint3/Sprint_3_Planning_Report.md)
🔗 [Sprint 3 Review](Documents/Sprint_Reports/Sprint3/Sprint_3_Review_Report.md)
🔗 [JaCoCo Code Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

---

### Sprint 4 - Finalization and Presentation

- Final features integrated
- Bugs fixed and system stabilized
- Project documentation completed
- Final project presentation prepared
- GUI-enabled Docker image created for the JavaFX application

🔗 [Sprint 4 Planning](Documents/Sprint_Reports/Sprint4/Sprint_4_Planning_Report.md)
🔗 [Sprint 4 Review](Documents/Sprint_Reports/Sprint4/Sprint_4_Review_Report.md)
🔗 [JaCoCo Code Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

---

### Sprint 5 - UI Localization

- Externalized all static text elements into `ResourceBundle` property files
- Implemented dynamic in-GUI language selector (`ComboBox`) for real-time locale switching
- Added support for 4 languages: English, Russian, Turkish, and Arabic
- Implemented automatic layout direction adjustment (RTL support for Arabic)
- Updated project documentation and GitHub repository

🔗 [Sprint 5 Planning](Documents/Sprint_Reports/Sprint5/Sprint_5_Planning_Report.md)
🔗 [Sprint 5 Review](Documents/Sprint_Reports/Sprint5/Sprint_5_Review_Report.md)
🔗 [UI Localization Documentation](Documents/Localization/UI_Localization.md)

---

### Sprint 6 - Database Localization, Code Review and Refactoring

- Implemented database-level localization support using translation tables and locale persistence.
- Added multilingual database content retrieval for supported languages.
- Verified UTF-8 compatibility and locale-aware data handling across the application.
- Conducted static code analysis using SonarQube and SonarScanner.
- Reviewed project metrics including code coverage, complexity, maintainability, and code duplication.
- Refactored controllers, services, DAO classes, and utility components to improve maintainability.
- Added JavaDoc documentation and standardized code formatting using Google Java Format.
- Prepared a formal Acceptance Test Plan including acceptance criteria and coverage matrix.
- Updated ER diagrams, UML diagrams, and additional architecture documentation.
- Verified stability through unit, integration, and end-to-end testing.

🔗 [Sprint 6 Planning](Documents/Sprint_Reports/Sprint6/sprint_6_planning_report.md)  
🔗 [Sprint 6 Review](Documents/Sprint_Reports/Sprint6/sprint_6_review_report.md)  
🔗 [Database Localization Report](Documents/Localization/DatabaseLocalizationReport.md)  
🔗 [Statistical Code Review Report](Documents/StatisticalСodeReviewReport.md)  
🔗 [Acceptance Test Plan](Documents/AcceptanceTestPlanning.pdf)

---

### Sprint 7 - Functional and Non-functional Testing

- Created and executed a comprehensive test plan covering functional, localization, usability, performance, security, and CI/CD testing.
- Executed 392 automated unit tests using Maven and JUnit, with all tests passing.
- Achieved 95% instruction coverage and 87% branch coverage using JaCoCo.
- Identified and fixed eight functional defects (BT-01 to BT-08).
- Conducted heuristic evaluation based on Nielsen's 10 Usability Heuristics, identifying 12 findings and fixing seven.
- Completed User Acceptance Testing with 40 successful test executions and a 100% pass rate.
- Conducted performance benchmarking using JMH.
- Performed static code quality analysis using SonarQube.
- Verified the Jenkins CI/CD pipeline, including automated build and test execution.
- Tested multilingual functionality in English, Russian, Turkish, and Arabic, including Arabic RTL support.

🔗 [Sprint 7 Planning Report](Documents/Sprint_Reports/Sprint7/Sprint_7_Planning_Report.md)
🔗 [Sprint 7 Test Plan](Documents/Sprint_Reports/Sprint7/Sprint_7_Test_Plan.md)
🔗 [Sprint 7 Review Report](Documents/Sprint_Reports/Sprint7/Sprint_7_Review_Report.md)
🔗 [Sprint 7 Bug Report](Documents/Reports/Sprint_7_Bug_Tracking.md)
🔗 [Sprint_7_Heuristic_Evaluation](Documents/Reports/Sprint_7_Heuristic_Evaluation.md)
🔗 [Sprint_7_Performans_Test](Documents/Reports/Sprint_7_Performans_Test.md)
🔗 [Sprint_7_UAT_Summary](Documents/Reports/Sprint_7_UAT_Summary.md)

## Documentation

- [Feature Documentation](Documents/Features.md) - full description of implemented features by role
- [UI Localization](Documents/Localization/UI_Localization.md) - localization framework, supported languages, RTL support, and guide for adding new languages
- [DB Localization Plan & Implementation Report](Documents/Localization/DatabaseLocalizationReport.md) — Sprint 6 formal deliverable: plan, strategy, and results
- [DB Localization Strategy](Documents/Localization/DB_Localization.md) — design approach, schema details, and validation
- [DB Localization Implementation](Documents/Localization/DB_Localization_Implementation.md) — code-level technical details with Java and SQL examples

---

## Repository Structure

```
/Documents          → Documentation and reports
/performance-results → Performance test results
/public_html        → JaCoCo code coverage report
/src                → Source code and tests
```

---

## Authors

- Olena Petrova
- Bayram Erdogan
- Grigorii Tishchuk
- Maria Kuznetsova

Course name and semester:

- Software Engineering Project TX00EY27-3012
- Academic Year 2026-2027
