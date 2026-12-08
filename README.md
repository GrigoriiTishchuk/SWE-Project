# EduJournal - Teacher's Gradebook and Report Card System

[![Demo – click to watch](https://img.shields.io/badge/▶%20Watch%20Demo-blue?style=for-the-badge)](https://github.com/user-attachments/assets/b260fe9f-2107-4b23-8744-ab71ecb2aaec)

---

## 1. Project Title & Overview

**EduJournal** is a Java/JavaFX desktop application that helps teachers manage student academic records - recording grades, calculating weighted averages, and generating PDF and CSV report cards - instead of doing it manually on paper or in scattered tools. Administrators manage users, groups, and courses; teachers enter and manage grades; students view their own results and report cards.

| | |
|---|---|
| **Project name** | EduJournal - Teacher's Gradebook and Report Card System |
| **Problem solved** | Manual, error-prone paper-based grade management |
| **Target users** | Administrators, Teachers, Students |
| **Main technologies** | Java 21, JavaFX 21, Hibernate 6, MariaDB, Jenkins, Docker, SonarQube |
| **Duration** | 8 sprints × 2 weeks (Aug 2026 – Dec 2026) |
| **Courses** | Software Engineering Project 1 (Ohjelmistotuotantoprojekti 1) TX00EY27-3012 · Software Engineering Project 2 (Ohjelmistotuotantoprojekti 2) TX00EY30-3012 |
| **Team** | Lucky7 - Bayram Erdogan, Grigorii Tishchuk, Olena Petrova, Maria Kuznetsova |

---

## 2. Product Vision

### Problem Statement

Teachers managing student grades through paper journals or spreadsheets face time-consuming manual calculations, arithmetic errors, and no unified way to generate and share report cards - EduJournal replaces this with a centralized, role-based desktop application that automates grade tracking and report generation for administrators, teachers, and students.

### Vision Statement

> Provide teachers, students, and administrators with a reliable, multilingual grade management system that removes paper-based workflows and delivers instant, accurate academic reporting.

### Main Goals

- Reduce time teachers spend calculating grades manually
- Eliminate errors in weighted average and report card calculations
- Provide a simple, role-specific interface for all user types
- Deliver a multilingual system supporting diverse users (EN, RU, TR, AR)
- Automate build, test, and deployment through CI/CD and containerization

### Key Features

- Role-based access control (Admin / Teacher / Student)
- Gradebook with configurable weighted assessment types (1–5 scale)
- Automatic weighted grade and average calculation
- PDF and CSV report card export
- 4-language UI with live switching (EN · RU · TR · AR + RTL layout)
- Database-level localization with UTF-8mb4 encoding
- Jenkins CI/CD pipeline with SonarQube static analysis
- Docker containerization and Docker Hub publishing

### Definition of Success

The project is complete when:
- All user stories are accepted
- ≥ 90% instruction code coverage (JaCoCo)
- All automated tests pass in the Jenkins pipeline
- SonarQube quality gate passes
- Docker image is published and functional
- Full multilingual support is verified for all 4 languages
- README, sprint reports, and diagrams are finalized

---

## 3. Project Plan & Sprint Structure

**Methodology:** Agile Scrum - 2-week sprints, Trello for backlog and task management, GitHub for version control, Discord for team communication.

| Sprint | Dates | Scrum Master | Focus |
|--------|-------|--------------|-------|
| Sprint 1 | 17.08 – 31.08.2026 | Grigorii Tishchuk | Project Planning & Vision |
| Sprint 2 | 31.08 – 14.09.2026 | Bayram Erdogan | Requirements & Database |
| Sprint 3 | 15.09 – 27.09.2026 | Maria Kuznetsova | UI Implementation & CI |
| Sprint 4 | 28.09 – 04.10.2026 | Olena Petrova | Docker Containerization |
| Sprint 5 | 20.10 – 03.11.2026 | Grigorii Tishchuk | UI Localization |
| Sprint 6 | 04.11 – 17.11.2026 | Olena Petrova | Database Localization & Code Quality |
| Sprint 7 | 17.11 – 01.12.2026 | Bayram Erdogan | Quality Assurance & Testing |
| Sprint 8 | 01.12 – 07.12.2026 | Maria Kuznetsova | Documentation & Finalization |

---

## Sprint 1 - Project Planning & Vision

**Scrum Master:** Grigorii Tishchuk

Established the project foundation through requirements gathering and planning.

- Formed Team Lucky7 and selected the project topic
- Created GitHub repository and Trello workspace
- Defined project vision statement and goals
- Designed Use Case Diagram (Admin, Teacher, Student roles)
- Created initial Entity-Relationship Diagram (ERD)
- Wrote initial user stories and product backlog
- Selected technology stack and defined project scope
- Identified project risks and constraints

**Diagrams:**
[Use Case Diagram](Documents/Diagrams/Use-Case-Diagram.png) · [ER Diagram](Documents/Diagrams/ER-diagram.png)

🔗 [Sprint 1 Planning Report](Documents/Sprint_Reports/Sprint1/Sprint_1_Planning_report.md)
🔗 [Sprint 1 Review Report](Documents/Sprint_Reports/Sprint1/Sprint_1_Review_Report.md)

---

## Sprint 2 - Requirements & Database

**Scrum Master:** Bayram Erdogan

Built the technical foundation: database schema, initial UI, and testing infrastructure.

**Functional requirements summary:**
- Administrators can manage users (students, teachers), academic groups, and courses
- Teachers can view assigned courses, enter and manage grades per student per assessment
- Students can view their own report card with grades and computed averages
- All users authenticate via username and password with role-based navigation
- The system stores and retrieves all academic data (users, courses, assessments, grades) via CRUD operations

**Implementation deliverables:**
- Implemented MariaDB relational schema (users, courses, assessments, grades)
- Developed CRUD operations for all core entities
- Implemented initial JavaFX screens based on Figma designs (login, teacher gradebook, student report card)
- Configured Maven project (`pom.xml`) and dependency management
- Integrated JUnit 5 unit testing framework
- Configured JaCoCo code coverage reporting

**Database technology:** MariaDB with Hibernate 6 / JPA ORM

**Database implementation overview:**
- 7 core entity tables: `users`, `students`, `academic_groups`, `courses`, `enrollments`, `assessments`, `grades`
- Each user has one role (ADMIN, TEACHER, STUDENT) and one optional student profile
- Students belong to academic groups; courses are linked to a teacher and an academic group
- Enrollments connect individual students to courses; assessments and grades are scoped per enrollment
- Hibernate manages entity mapping, relationships, and transactions via JPA annotations
- JPQL with bound parameters used throughout the DAO layer for safe, type-aware queries
- All tables use UTF-8mb4 encoding with utf8mb4_unicode_ci collation for full Unicode support

**Unit testing strategy:** JUnit Jupiter 5.14.0 + Mockito 5.11.0 for unit and mock testing; JaCoCo 0.8.12 for coverage reporting.

**Diagrams:**
[Use Case Diagram](Documents/Diagrams/Use-Case-Diagram-Updated.png) · [ER Diagram](Documents/Diagrams/ER-diagram-Updated.png) · [Relational Model](Documents/Diagrams/db_relational_model_Updated.png) · [DB Tables](Documents/Diagrams/DB_TABLES.png)

🔗 [Sprint 2 Planning Report](Documents/Sprint_Reports/Sprint2/Sprint_2_Planning_Report.md)
🔗 [Sprint 2 Review Report](Documents/Sprint_Reports/Sprint2/Sprint_2_Review_Report.md)
🔗 [Database Configuration](Documents/Diagrams/DatabaseConfiguration.md)

---

## Sprint 3 - UI Implementation & CI

**Scrum Master:** Maria Kuznetsova

Delivered the complete application — all UI screens, all core features, and all business logic were implemented in this sprint. Established the Jenkins CI/CD pipeline and expanded the test suite.

**UI framework and design approach:**
- JavaFX 21 with FXML markup for declarative UI definition — view structure is defined in `.fxml` files, cleanly separated from controller logic
- Figma used for wireframe design before implementation — screens were designed as a cohesive system before any code was written
- CSS stylesheets applied for consistent component styling across buttons, tables, and form elements
- Role-based navigation: each role (Admin, Teacher, Student) gets a dedicated sidebar and dashboard loaded at login
- Reusable UI components: `TopBar` (language selector, logout), `StatCard` (dashboard statistics), `GradeDistributionCard`, sidebar navigation
- Scene switching handled centrally to support live locale reloading without application restart

**All screens implemented:**
- Login with role-based navigation
- Admin: Dashboard, User Management (students & teachers), Academic Group Management, Course Management
- Teacher: Dashboard, Gradebook with grade entry and assessment management, Course Report
- Student: Dashboard, Report Card
- Shared: Own Profile page

**All core features implemented:**
- User authentication with jBCrypt password hashing
- Full CRUD for users, groups, courses, assessments, and grades
- Weighted grade calculation (1–5 scale) with percentage display
- CSV and PDF report card export
- Grade distribution statistics for all roles
- Inline grade editing with cancel/revert support

**Jenkins pipeline stages:**
1. **Checkout** - clone from GitHub main branch
2. **Create .env** - inject database credentials
3. **Build** - `mvn clean test` (excludes E2E tests)
4. **Test** - JUnit test execution and report publishing
5. **Coverage** - JaCoCo report generation and HTML publishing

**Code coverage target:** ≥ 80% instruction coverage via JaCoCo

🔗 [Sprint 3 Planning Report](Documents/Sprint_Reports/Sprint3/Sprint_3_Planning_Report.md)
🔗 [Sprint 3 Review Report](Documents/Sprint_Reports/Sprint3/Sprint_3_Review_Report.md)
🔗 [JaCoCo Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

---

## Sprint 4 - Docker Containerization

**Scrum Master:** Olena Petrova

Containerized the application and published to Docker Hub.

**Purpose of Docker:** Provide a reproducible, platform-independent runtime for both development and testing. Eliminates database setup inconsistencies across team members' machines.

**Services containerized:**
- `edujournal-db` - MariaDB database container
- `edujournal-frontend` - JavaFX application container (GUI-enabled, X11 forwarding)

**Dockerfile overview:** Multi-stage build - Maven stage compiles the JAR; runtime stage uses Eclipse Temurin JDK 21 with JavaFX and X11 libraries for GUI rendering inside the container.

**Docker Compose:** Defines both services with a shared Docker network, environment file injection (`.env.docker`), and volume mounts for configuration.

**Used in development/testing:** Each developer pulls the MariaDB container to avoid local database setup. The Jenkins pipeline builds and pushes the application image after every successful build.

**Published image:** [`gregtish/edujournal-frontend:latest`](https://hub.docker.com/r/gregtish/edujournal-frontend)

🔗 [Sprint 4 Planning Report](Documents/Sprint_Reports/Sprint4/Sprint_4_Planning_Report.md)
🔗 [Sprint 4 Review Report](Documents/Sprint_Reports/Sprint4/Sprint_4_Review_Report.md)

---

## Sprint 5 - UI Localization

**Scrum Master:** Grigorii Tishchuk

Implemented full multilingual UI support using Java ResourceBundle.

**Supported UI languages:**

| Code | Language | Notes |
|------|----------|-------|
| `en_US` | English | Default locale |
| `ru_RU` | Russian | Cyrillic character support |
| `tr_TR` | Turkish | Special character support |
| `ar_SA` | Arabic | Full RTL layout support |

**Localization approach:**
- All static UI text externalized to `.properties` resource files per locale
- In-GUI language selector (`ComboBox`) in the header - switches locale without restarting the application
- RTL layout applied automatically for Arabic via JavaFX `NodeOrientation.RIGHT_TO_LEFT`
- Dynamic switching updates labels, tables, buttons, and messages in real time


🔗 [Sprint 5 Planning Report](Documents/Sprint_Reports/Sprint5/sprint_5_planning_report.md)
🔗 [Sprint 5 Review Report](Documents/Sprint_Reports/Sprint5/sprint_5_review_report.md)
🔗 [UI Localization Documentation](Documents/Localization/UI_Localization.md)

---

## Sprint 6 - Database Localization

**Scrum Master:** Olena Petrova

Extended localization to the database layer and improved code quality via static analysis.

**Language/region-specific data handling:**
- `assessment_type_translation(type_key, lang, name)` - localized names for assessment types with English fallback
- `role_translation(role_key, lang, label)` - localized role labels read from the database at runtime
- `preferred_locale` column in `users` table - restores the user's preferred language on login
- All tables use `utf8mb4` encoding with `utf8mb4_unicode_ci` collation for full Unicode support

**Migration / schema changes:** Translation tables and the locale column were added via SQL migration scripts. Hibernate entity mappings were updated accordingly.

**Validation approach:** Unit tests verify locale-aware data retrieval; end-to-end tests confirm that UI reflects database-sourced translated labels for all 4 languages.

**Code quality:** SonarQube with SonarScanner identified code smells, duplication, and maintainability issues. Controllers, services, DAOs, and utilities were refactored. JavaDoc added; code formatted with Google Java Format. Formal Acceptance Test Plan prepared.

🔗 [Sprint 6 Planning Report](Documents/Sprint_Reports/Sprint6/sprint_6_planning_report.md)
🔗 [Sprint 6 Review Report](Documents/Sprint_Reports/Sprint6/sprint_6_review_report.md)
🔗 [Database Localization Report](Documents/Localization/DatabaseLocalizationReport.md)
🔗 [Statistical Code Review Report](Documents/StatisticalСodeReviewReport.md)
🔗 [Acceptance Test Plan](Documents/AcceptanceTestPlanning.pdf)

---

## Sprint 7 - Quality Assurance

**Scrum Master:** Bayram Erdogan

Comprehensive quality assurance covering functional testing, usability evaluation, performance benchmarking, and static analysis.

**SonarQube usage and metrics:**
- Quality gate: **passed**
- Metrics reviewed: coverage, complexity, duplication, maintainability
- Code smells identified and resolved; duplicate logic refactored

![SonarQube Dashboard](Documents/screenshots/sonar-dashboard.png)

**Code quality goals:** ≥ 90% instruction coverage, zero critical code smells, quality gate green.

**Functional and non-functional testing results:**

| Metric | Result |
|--------|--------|
| Unit tests | 403 / 403 passed (100%) |
| Instruction coverage (JaCoCo) | 95% |
| Branch coverage | 87% |
| UAT test cases | 40 / 40 passed (100%) |
| Bugs found & fixed | 10 (BUG-01 to BUG-10) |
| Heuristic findings | 12 identified, 7 fixed |

**Testing tools:** JUnit 5, Mockito, TestFX (E2E), JaCoCo, JMH (performance), Nielsen's 10 Heuristics (usability), SonarQube (static analysis).

🔗 [Sprint 7 Planning Report](Documents/Sprint_Reports/Sprint7/Sprint_7_Planning_Report.md)
🔗 [Sprint 7 Test Plan](Documents/Sprint_Reports/Sprint7/Sprint_7_Test_Plan.md)
🔗 [Sprint 7 Review Report](Documents/Sprint_Reports/Sprint7/Sprint_7_Review_Report.md)
🔗 [Bug Tracking Report](Documents/Reports/Sprint_7_Bug_Tracking.md)
🔗 [Heuristic Evaluation](Documents/Reports/Sprint_7_Heuristic_Evaluation.md)
🔗 [Performance Test Results](Documents/Reports/Sprint_7_Performans_Test.md)
🔗 [UAT Summary](Documents/Reports/Sprint_7_UAT_Summary.md)

---

## Sprint 8 - Documentation & Finalization

**Scrum Master:** Maria Kuznetsova

Final sprint - completing all documentation, polishing the codebase, and preparing the project for handover and presentation.

**Technical documentation:**
- README updated to cover all 8 sprints per course requirements
- [Jenkinsfile](Jenkinsfile) - CI/CD pipeline stages documented inline
- [Dockerfile](Dockerfile) - containerization approach documented
- [sonar-project.properties](sonar-project.properties) - SonarQube configuration

**User documentation:**
- [Feature Documentation](Documents/Features.md) - all implemented features described by role
- [Database Configuration Guide](Documents/Diagrams/DatabaseConfiguration.md)
- [UI Localization Guide](Documents/Localization/UI_Localization.md) - includes instructions for adding new languages

**API documentation:**
- [Data Access API](Documents/API/Data_Access_API.md) - internal DAO/service layer API reference

**Final system architecture diagrams:**

| Diagram | Link |
|---------|------|
| Class Diagram | [ClassDiagram_Edujournal.png](Documents/Diagrams/ClassDiagram_Edujournal.png) |
| Package Diagram | [PackageDiagram_Edujournal.png](Documents/Diagrams/PackageDiagram_Edujournal.png) |
| Sequence Diagram | [SequenceDiagram_Edujournal.png](Documents/Diagrams/SequenceDiagram_Edujournal.png) |
| ER Diagram | [ER-diagram-Updated.png](Documents/Diagrams/ER-diagram-Updated.png) |
| Relational Model | [db_relational_model_Updated.png](Documents/Diagrams/db_relational_model_Updated.png) |

🔗 [Quality Assurance Summary](Documents/Reports/EduJournal_Quality_Assurance_Summary.pdf)
🔗 [Sprint 8 Planning Report](Documents/Sprint_Reports/Sprint8/Sprint_8_Planning_Report.md)
🔗 [Sprint 8 Review Report](Documents/Sprint_Reports/Sprint8/Sprint_8_Review_Report.md)

---

## 12. How to Run the Project

### Prerequisites

- Java 21 (JDK)
- Maven 3.x
- MariaDB (running instance)
- Git
- Docker (for containerized run)
- **Windows:** Xming or VcXsrv - start XLaunch before running the Docker container
- **macOS:** XQuartz - start before running the Docker container

### Environment Setup

1. Clone the repository:
```bash
git clone https://github.com/GrigoriiTishchuk/SWE-Project.git
cd SWE-Project
```

2. Copy the example environment file and fill in your database credentials:
```bash
cp .env.example .env
```

3. Set up the database - see [DatabaseConfiguration.md](Documents/Diagrams/DatabaseConfiguration.md) for schema initialization steps.

### Run Locally

```bash
mvn javafx:run
```

### Run with Docker

[DockerHub Repository](https://hub.docker.com/r/gregtish/edujournal-frontend)

Copy `.env.docker.example` to `.env.docker` and fill in your credentials:
```bash
cp .env.docker.example .env.docker
```

Pull the image:
```bash
docker pull gregtish/edujournal-frontend:latest
```

Make sure MariaDB is running locally, then run the application:
```bash
docker run --rm -e DISPLAY=host.docker.internal:0.0 -v ".env.docker:/app/.env" gregtish/edujournal-frontend:latest
```

> **Windows:** Xming (or VcXsrv) must be running with **Disable access control** checked before launching the container.


### How to Access the Application

The application launches as a JavaFX desktop window. Log in with your role credentials (Admin / Teacher / Student). Language can be switched from the header dropdown at any time without restarting.

---

## 13. Testing Instructions

### Run Unit Tests

```bash
mvn test
```

### Generate JaCoCo Coverage Report

```bash
mvn clean verify
```

Report is generated in `public_html/index.html`.
View online: [JaCoCo Coverage Report](https://users.metropolia.fi/~grigorit/devops/jacoco/)

### Run End-to-End UI Tests (TestFX)

```bash
mvn test -Pui-tests
```

### Run Performance Benchmarks (JMH)

```bash
mvn clean verify -Pperformance
```

Results saved to `performance-results/`.

### SonarQube Analysis

```bash
mvn sonar:sonar
```

Requires a running SonarQube instance. See [sonar-project.properties](sonar-project.properties) for configuration.

---

## 14. Repository Structure

```
/Documents
│   ├── /API                    → Data Access API documentation
│   ├── /Diagrams               → UML, ER, and relational model diagrams
│   ├── /Localization           → UI and DB localization documentation
│   ├── /Reports                → Bug tracking, UAT, heuristic, performance reports
│   ├── /Sprint_Reports         → Planning and review reports for all 8 sprints
│   └── /screenshots            → Application and report screenshots
/performance-results            → JMH performance benchmark output
/public_html                    → JaCoCo code coverage HTML report
/src
│   ├── /main/java/com/edujournal
│   │   ├── /backend            → Service layer and utilities
│   │   ├── /config             → Application configuration
│   │   ├── /dao                → Data Access Objects (database queries)
│   │   ├── /database           → Database connection setup
│   │   ├── /entity             → JPA entity classes
│   │   ├── /model              → Domain model classes
│   │   └── /view               → JavaFX UI controllers (admin, teacher, student, common)
│   ├── /main/resources
│   │   ├── /css                → Stylesheets (buttons, components, tables)
│   │   ├── /database           → schema.sql and data.sql
│   │   ├── /images             → Application images and icons
│   │   ├── /META-INF           → persistence.xml (JPA configuration)
│   │   └── MessagesBundle_*.properties → Locale files (EN, RU, AR, TR + default)
│   └── /test                   → JUnit unit tests and TestFX UI tests
Dockerfile                      → Multi-stage Docker build
Jenkinsfile                     → CI/CD pipeline definition
pom.xml                         → Maven build and dependency configuration
sonar-project.properties        → SonarQube analysis configuration
```

---

## 15. Authors

| Name | Role |
|------|------|
| Bayram Erdogan | Developer / QA - testing |
| Grigorii Tishchuk | Developer / DevOps - Docker, Jenkins CI/CD |
| Olena Petrova | Developer / QA - SonarQube, code quality |
| Maria Kuznetsova | Developer / Full-Stack - core logic, UI/UX, code review |

**Courses:** Software Engineering Project 1 (Ohjelmistotuotantoprojekti 1) TX00EY27-3012   
Software Engineering Project 2 (Ohjelmistotuotantoprojekti 2) TX00EY30-3012  
**Institution:** Metropolia University of Applied Sciences  
**Academic Year:** 2026–2027
