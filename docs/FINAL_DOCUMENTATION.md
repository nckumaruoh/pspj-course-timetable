# Final Documentation — Course Registration & Timetable Builder

## Objective

Create a clash-free student timetable and provide a concise course-load report.

## Procedure

1. Define each registration by code, course title, day and start hour.
2. Before accepting a course, compare its slot with all saved registrations.
3. Reject a registration that shares the same day and hour.
4. Print accepted registrations in timetable form.
5. Calculate total registrations, Monday courses and average start hour.

## Test trace

| Test | Expected outcome | Result |
|---|---|---|
| Register PSPJ, Monday 09:00 | Accepted | Passed |
| Register DS, Tuesday 11:00 | Accepted | Passed |
| Register course Monday 09:00 | Rejected as clash | Passed |
| Print report | Three accepted courses, one Monday course, 11.3 average start hour | Passed |

## Checklist

- [x] Twelve weekly source milestones
- [x] Runnable Week 12 release
- [x] Clash-validation test
- [x] Execution evidence
- [x] Procedure, trace and exact output record in every Week 01–12 folder
- [x] Correct command mapping for every independently runnable milestone
