# Course Registration & Timetable Builder

PSPJ Java project developed as twelve incremental, reviewable weekly milestones.

## Learning progression

| Weeks | Focus |
| --- | --- |
| 01–03 | Project charter, course selection and basic timetable allocation |
| 04–06 | Conflict checks, methods and arrays |
| 07–09 | Reusable methods, recursive search and course objects |
| 10–12 | Input validation, persistence, collections and analytics |

## Run a milestone

Open the required week folder, then compile and run its Java source. Each weekly folder includes a procedure, execution trace and exact console-output record in addition to any earlier evidence file.

~~~text
Weeks 01–06: javac CourseTimetable.java && java CourseTimetable
Week 07:      javac CourseCatalog.java && java CourseCatalog
Week 08:      javac TimetableSearch.java && java TimetableSearch
Week 09:      javac Course.java && java CourseDemo
Week 10:      javac RegistrationGuard.java && echo 7 | java RegistrationGuard
Week 11:      javac RegistrationFile.java && java RegistrationFile
Week 12:      javac TimetableAnalytics.java && java TimetableAnalytics
~~~

Week 11 writes registered-courses.txt in its own working folder. The file is intentionally generated at runtime and is not required in version control.

## Submission record

Each week is a separate Git commit. Learners should pull the repository, complete only the active weekly target, verify output, commit, push, and submit the commit link with an output screenshot.

## Final release

The final program registers courses, detects same-slot clashes, prints the timetable and calculates simple timetable analytics.

~~~text
cd week-12
javac TimetableAnalytics.java
java TimetableAnalytics
~~~

See [`docs/FINAL_DOCUMENTATION.md`](docs/FINAL_DOCUMENTATION.md) for the procedure and test trace.
