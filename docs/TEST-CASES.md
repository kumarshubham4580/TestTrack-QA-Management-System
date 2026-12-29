# Test Cases – TestTrack

Execute each case and record actual result, status, date and evidence. These are planned tests, not claimed results.

| ID | Scenario | Steps | Expected result | Priority |
|---|---|---|---|---|
| TC-01 | Open dashboard | Visit `/` | Dashboard loads with Test Cases and Bug Tracker tabs | High |
| TC-02 | Create valid test case | Fill title, module, steps and submit | New test case appears in list | High |
| TC-03 | Blank test title | Submit form with title empty | Browser prevents submission | High |
| TC-04 | Mark test as Pass | Change a test status to Pass | Status updates and pass count increases | High |
| TC-05 | Create valid bug | Fill bug title, severity and description | Bug appears in bug tracker | High |
| TC-06 | Update bug status | Change Open to In Progress | New status is displayed | Medium |
| TC-07 | Health endpoint | GET `/api/health` | HTTP 200 and status UP | Medium |
| TC-08 | Get test cases | GET `/api/testcases` | HTTP 200 and JSON array | High |
| TC-09 | Invalid test status | PATCH status with `Unknown` | HTTP 400 | Medium |
| TC-10 | Non-existing bug | PATCH `/api/bugs/99999/status` | HTTP 404 | Medium |
| TC-11 | Responsive layout | Open dashboard on mobile width | Forms and tables remain usable | Medium |
| TC-12 | Data persistence | Add item, restart local app | Note: H2 is in-memory; data resets | Low |

## Execution record template
| Test ID | Actual result | Pass/Fail/Blocked | Evidence / notes | Date |
|---|---|---|---|---|
| TC-01 | | | | |
