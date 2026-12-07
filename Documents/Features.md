# EduJournal – Feature Documentation

**Project:** EduJournal – Teacher's Gradebook and Report Card System
**Team:** Lucky7

---

## Overview

EduJournal is a Java desktop application for managing student academic records. It supports three user roles — Administrator, Teacher, and Student — each with role-specific views and permissions.

---

## Authentication & Security

- Username and password login with input validation
- Passwords hashed with jBCrypt (no plain-text storage)
- Role-based navigation: each role opens its own dashboard after login
- Error messages shown on invalid credentials

---

## Multilingual Support

- Four supported languages: English (en_US), Russian (ru_RU), Turkish (tr_TR), Arabic (ar_SA)
- In-header language selector (ComboBox) — switches locale without restarting the application
- RTL layout applied automatically for Arabic via JavaFX `NodeOrientation.RIGHT_TO_LEFT`
- Dynamic switching updates all labels, tables, buttons, and messages in real time
- Selected language is persisted per user in the database — restored automatically on next login
- Assessment type names and role labels are localized from the database (`assessment_type_translation`, `role_translation` tables) with English fallback

---

## Administrator Features

### Dashboard
- Summary statistics: total students, teachers, courses, and groups
- Grade distribution card showing breakdown across all courses
- Quick action panel with buttons: Add Student, Add Teacher, Add Course, Add Group, View Students, View Teachers, View Courses, View Groups
- Search box that filters the quick action buttons in real time

### User Management
- Add, edit, and delete student and teacher accounts
- Accounts are created with an auto-generated username, email, and temporary password
- View full student and teacher lists with search and filter

### Academic Group Management
- Create and manage academic groups
- Assign and remove students from groups

### Course Management
- Create courses with name, code, teacher, academic group, and start/end dates
- View all courses with search and filter

### Reports
- View individual student report cards from the student list

---

## Teacher Features

### Dashboard
- Displays the number of active courses assigned to the teacher
- Grade distribution statistics card
- Quick action panel with buttons: Add Assessment, View Courses, Add Grade, View Profile, Generate Course Report
- Search box that filters the quick action buttons in real time

### Gradebook
- View assigned courses and student lists
- Filter students by academic group
- Add assessments per course (assignments, exams, projects, with weights)
- Enter and update grades per student per assessment via inline editing; cancel reverts unsaved changes
- Automatic weighted grade calculation (1–5 scale) displayed with percentage (e.g. `5 (95.5%)`)
- View final grade per course per student

### Reports
- Export gradebook to CSV or PDF
- Generate per-course report (includes group information)

---

## Student Features

### Dashboard
- Shows enrolled courses, total credits, and average grade across all courses
- Grade distribution card showing personal grade breakdown

### Report Card
- Per-course table showing all assessments and entered grades
- Final grade column computed automatically from assessment weights
- Average grade shown across all enrolled courses

---

## User Profile

- All roles can view and edit their own profile (name, email, password)
- Profile page accessible from the navigation header

---

## Grade Calculation

- Final course grade calculated as a weighted average of assessment grades (scale 1–5)
- A dash (—) is shown if not all grades have been entered
- Average grade across courses is shown on dashboard and report card

---

## CI/CD & DevOps

### Jenkins Pipeline
- Automated pipeline: checkout → Maven build → JUnit tests → JaCoCo coverage report
- Runs on every push to ensure build stability

### Docker
- Local Docker image of the application available for testing
- MariaDB containerized with Docker for consistent setup across environments

### Testing
- JUnit 5 unit tests for backend services and grade logic
- TestFX end-to-end tests covering login, student/teacher/group/course creation
- JaCoCo code coverage reports generated on each CI run

---

## Technologies

| Layer | Technology |
|---|---|
| Language | Java 21 |
| UI | JavaFX |
| Database | MariaDB |
| Data Access | JPA (Hibernate) |
| Security | jBCrypt |
| Build | Maven |
| Testing | JUnit 5, TestFX, JaCoCo |
| CI/CD | Jenkins |
| Containers | Docker |
| Version Control | GitHub |
