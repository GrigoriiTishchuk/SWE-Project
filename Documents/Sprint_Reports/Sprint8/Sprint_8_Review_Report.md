# Software Engineering Project 2 - Sprint 8 Review Report

## Sprint 8 Review - EduJournal (Documentation & Finalization)

- **Project:** EduJournal - Teacher's Gradebook and Report Card System
- **Sprint Duration:** 01.12.2026 – 07.12.2026
- **Team Members:** Bayram Erdogan, Grigorii Tishchuk, Olena Petrova, Maria Kuznetsova
- **Scrum Master:** Maria Kuznetsova

---

## 1. Sprint 8 Goal

The goal of Sprint 8 was to finalize all project documentation, verify the overall consistency and completeness of the repository, and prepare the project for submission and handover.

The sprint focused on completing the README to cover all 15 mandatory sections across all 8 sprints, updating technical and user documentation to accurately reflect the final application, reviewing all sprint reports for consistency, verifying that all linked files and diagrams are present and correct, and performing a final check of the CI/CD pipeline, Docker image, and SonarQube quality gate.

---

## 2. Sprint Outcome Summary

- Sprint 8 successfully completed all planned documentation and finalization tasks for the EduJournal project.
- The README was updated to fully cover all 15 mandatory sections as specified in the course requirements, including all 8 sprints with links to planning and review reports.
- Feature documentation was updated to reflect the full implemented feature set, including multilingual support, user profile management, grade distribution statistics, and all role-specific features.
- The Data Access API reference was updated to cover all DAO and service layer classes, including previously undocumented services and methods.
- All sprint reports were reviewed for consistency with the README, and identified discrepancies were resolved.
- The repository was audited for broken links, missing files, and incorrect diagram references. All issues were corrected.
- The Jenkins CI/CD pipeline was verified as functional, and the Docker image remained published and accessible on Docker Hub.
- The SonarQube quality gate remained in a passed state for the final codebase.
- Sprint 8 planning and review reports were created and committed to the repository.
- The project repository was organized and prepared for final submission.

---

## 3. Completed Tasks

### 3.1 README Finalization

- Updated the README to cover all 15 mandatory sections per course requirements.
- Added functional requirements summary and Use Case Diagram reference to Sprint 2 section.
- Verified all sprint sections contain required information: methodology, sprint goals, diagrams, and links to planning and review reports.
- Corrected diagram links — Sprint 1 references original diagrams, all subsequent sprints reference updated versions.
- Moved DockerHub Repository link to the top of the Run with Docker section for better visibility.
- Removed broken links and restored correct links after merging missing Sprint 7 documents from the main branch.
- Added Quality Assurance Summary PDF link to the Sprint 8 section.
- Updated Authors section with accurate role descriptions for all team members.

### 3.2 Feature Documentation Update

- Updated Features.md to reflect the complete implemented feature set.
- Added a full Multilingual Support section covering 4 languages, RTL layout, live language switching, and locale persistence.
- Added User Profile section documenting the profile management feature available to all roles.
- Updated Administrator features with grade distribution statistics and quick action panel.
- Updated Teacher features with group filtering, inline grade editing, percentage display, and course report generation.
- Updated Student features with grade distribution card on the dashboard.

### 3.3 Data Access API Documentation Update

- Updated Data_Access_API.md to cover all DAO and service layer classes.
- Added LocalizationDAO with its methods for database-driven localization.
- Added missing methods to existing DAOs: `UserDAO.updateLocale()`, `CourseDAO.findByNameAndGroupId()`.
- Expanded the Service Layer section to include UserService, StudentService, CourseService, AcademicGroupService, EnrollmentService, and AssessmentsService.
- Added DashboardStatisticsService covering grade distribution analytics for all roles.
- Added notes on locale persistence and its integration with AuthService.

### 3.4 Sprint Report Review and Consistency Check

- Reviewed all sprint planning and review reports against the README for consistency.
- Removed references to Japanese locale from Sprint 5 planning report — Japanese was listed in assumptions and definition of done but was never implemented.
- Verified that sprint report links in the README point to existing files.
- Merged missing Sprint 7 documents (Review Report, Bug Tracking, Performance Test Results) from the main branch into the working branch.
- Created Sprint 8 Planning and Review Reports.

### 3.5 Repository Audit

- Verified all diagram links in the README point to existing files.
- Confirmed all sprint report links resolve correctly.
- Verified all documentation links in Sprint 8 (Features, API, Localization Guide, Database Configuration).
- Confirmed Docker Hub image is published and accessible.
- Verified the Jenkins pipeline executes successfully with the final codebase.
- Confirmed SonarQube quality gate is in a passed state.

---

## 4. What Went Well

- Documentation review revealed and resolved several consistency issues across sprint reports and the README.
- The structured approach to auditing the repository against the course requirements checklist ensured full coverage of all mandatory sections.
- Merging the main branch resolved missing Sprint 7 documents efficiently.
- All planned Sprint 8 deliverables were completed within the sprint.

---

## 5. What Could Be Improved

- Sprint report detail varied across sprints — earlier reports could have been more consistent in structure and level of detail.
- Some documentation updates could have been made incrementally throughout the project rather than consolidated in the final sprint.

---

## 6. Communication & Challenges

Team communication was conducted via Discord and onsite at the university. Members shared progress updates, flagged missing or inconsistent content, and coordinated documentation tasks throughout the sprint.

**Challenges faced:**
- All team members had exam tests for other courses on the day before the final presentation, which significantly reduced available time for final reviews and preparation during the last days of the sprint.
- The overlap between academic deadlines and project finalization required careful prioritization to ensure all critical deliverables were completed on time.

---

## 7. Team Contributions

| Team Member Name | Assigned Tasks | Time Spent (hrs) | In-class tasks |
|:---|:---|:----------------:|:---:|
| **Maria Kuznetsova** *(Scrum Master)* | README finalization, feature and API documentation updates, sprint report consistency review, sprint 8 reports |       15h        | Submitted |
| **Bayram Erdogan** | Final testing verification |        5h        | Submitted |
| **Grigorii Tishchuk** | CI/CD pipeline verification, Docker image check |        5h        | Submitted |
| **Olena Petrova** | Documentation review, repository cleanup |        8h        | Submitted |

---

## 8. Submission Summary

| Deliverable | Status |
|:---|:---|
| **Sprint 8 Planning Report** | Submitted |
| **Sprint 8 Review Report** | Submitted |
| **README - all 15 sections complete** | Submitted |
| **Feature Documentation (Features.md)** | Submitted |
| **Data Access API Documentation** | Submitted |
| **UI Localization Guide** | Submitted |
| **Database Configuration Guide** | Submitted |
| **Final Architecture Diagrams** | Submitted |
| **Quality Assurance Summary** | Submitted |
| **Jenkins CI/CD Pipeline** | Functional |
| **Docker Image (Docker Hub)** | Published |
| **SonarQube Quality Gate** | Passed |
| **GitHub Repository** | Finalized |
| **Trello Backlog** | Updated |
