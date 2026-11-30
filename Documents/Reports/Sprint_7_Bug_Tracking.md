# EduJournal - Sprint 7 Bug Tracking Report

**Project:** EduJournal - Teacher's Gradebook and Report Card System  
**Sprint:** 7 - Project Testing, Functional and Non-functional Testing

---

## Test Engineers

| Name | Role |
|---|---|
| Maria Kuznetsova | Developer |
| Bayram Erdogan | Developer |
| Olena Petrova | Developer |
| Grigorii Tishchuk | Developer |

---

## Bugs

| ID | Type | Description | Severity | Status | Fix Implemented | Evidence |
|---|---|---|---|---|---|---|
| BUG-01 | Functional | Teacher edit form did not include a phone number field — teacher phone could not be updated, unlike the equivalent student form | Low | Fixed | Added a phone number TextField to the teacher edit form in AdminTeacherController. The field was already implemented for student editing but was missing from the teacher edit dialog. | <img src="../screenshots/BT_01_fixed.png" width="200"> |
| BUG-02 | Functional | Course details view did not display start and end dates despite this data existing in the database | Low | Fixed | Updated CourseController to render startDate and endDate fields in the course details view. The values were already persisted in the database but were not bound to any UI element. | <img src="../screenshots/BT_02_fixed.png" width="200"> |
| BUG-03 | Security | Forgot Password on the login screen allowed any user to reset any other account's password by entering only a username — no identity verification required | High | Fixed | (1) Removed the Forgot Password input form from the login screen; it now shows a contact-admin info alert. (2) Added a Change Password card to Own Profile requiring current-password verification via BCrypt before accepting a new password. (3) Added a Reset Password button to the Admin panel (Student and Teacher Management) with a confirmation dialog — only administrators can perform this action. | <img src="../screenshots/BT_08_fixed.png" width="200"> |
| BUG-04 | Usability | Editing an existing assessment did not apply a position change — the position field was visible and pre-filled in the edit form but its value was silently ignored on save | Medium | Fixed | Updated the assessment update logic to read the selected position value from the edit form and reorder the assessment list accordingly when saving. | <img src="../screenshots/BT_04_fixed.png" width="200"> |
| BUG-05 | Usability | Final grade column in the teacher gradebook showed a dash with no explanation when assessment grades were incomplete — teachers did not know what action was required | Low | Fixed | Added a tooltip to the final grade dash cell: 'Final grade will appear once all assessment grades are filled in.' The tooltip appears on hover and is localized in all five supported languages. | <img src="../screenshots/BT_03_fixed.png" width="200"> |
| BUG-06 | Usability | Final grade column in the student report showed a dash with no explanation — students did not know why the grade was absent | Low | Fixed | Applied the same tooltip fix to the student report page, consistent with the teacher gradebook fix. | <img src="../screenshots/BUG_06_fixed.png" width="200"> |
| BUG-07 | Usability | Own Profile edit mode had no Cancel button — users could not discard unsaved changes without navigating away from the page | Low | Fixed | Added a Cancel button to OwnProfilePage that restores all original field values and exits edit mode without saving any changes. | <img src="../screenshots/BT_05_fixed.png" width="200"> |
| BUG-08 | Usability | Teacher gradebook grade editing had no Cancel button — teachers could not discard unsaved grade changes | Low | Fixed | Added a Cancel button to the grade editing mode in the gradebook that restores the original grade values and exits edit mode. | <img src="../screenshots/BT_06_fixed.png" width="200"> |
| BUG-09 | Usability | Submitting an invalid grade showed a validation alert and then exited edit mode — the teacher had to re-enter edit mode to correct the value, losing other grades entered in the same session | Medium | Fixed | Updated grade validation to keep the form in edit mode when an error occurs. The alert is shown but edit mode remains active so the teacher can correct the invalid value and continue without losing other changes. | <img src="../screenshots/BT_07_fixed.png" width="200"> |
| BUG-10 | Functional | Final grade calculation crashed with IllegalArgumentException when a student had fewer grades recorded than the total number of assessments — caused by using studentGrades.size() < colCount as the completeness check, which passes when grades exist for wrong assessment IDs | High | Fixed | Replaced the size-based check in GradesTab.computeFinalGrade with a loop over each assessment that calls gradeMap.get(a.getId()) — returns the em dash immediately if any specific assessment grade is missing or null, preventing the mismatched arrays from reaching GradeCalculator.calculateWeightedAverage. | <img src="../screenshots/BUG_10_fixed.png" width="200"> |

All defects were addressed, and their status was updated to Fixed in the issue tracking documentation.

---

## Results Summary

- **Total Bugs Found:** 10
- **Bugs Fixed:** 10
- **Bugs Remaining:** 0

---

