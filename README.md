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

Open the required `week-XX` folder, then compile and run its Java source. Each weekly folder includes an `EVIDENCE.md` file describing the verification target.

```text
javac CourseTimetable.java
java CourseTimetable
```

## Submission record

Each week is a separate Git commit. Learners should pull the repository, complete only the active weekly target, verify output, commit, push, and submit the commit link with an output screenshot.

## Final release

The final program registers courses, detects same-slot clashes, prints the timetable and calculates simple timetable analytics.

```text
cd week-12
javac TimetableAnalytics.java
java TimetableAnalytics
```

See [`docs/FINAL_DOCUMENTATION.md`](docs/FINAL_DOCUMENTATION.md) for the procedure and test trace.
