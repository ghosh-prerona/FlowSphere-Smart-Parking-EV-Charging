# Manual Test Checklist

Use JDK 17+ and a desktop environment capable of displaying Swing windows. Record the actual outcome/date on the submission copy; this checklist is a plan, not a claim that every test has been run.

| ID | Test | Steps | Expected observation | Actual result |
|---|---|---|---|---|
| T01 | Launch | Run `run.bat` or `java -jar FlowSphere.jar` | Dashboard window opens | To be completed |
| T02 | Start engine | Click Start Engine | Arrival and worker events begin appearing | To be completed |
| T03 | Stop engine | Click Stop Engine | Producer/workers are interrupted; stop event appears | To be completed |
| T04 | FCFS | Select FCFS while using synchronized-list mode | Oldest arrival is selected next | To be completed |
| T05 | EDF | Select EDF while using synchronized-list mode | Request with smallest deadline value is selected next | To be completed |
| T06 | Priority aging | Select Priority with Aging and allow requests to wait | Waiting requests may receive priority increments | To be completed |
| T07 | Blocking queue | Enable BlockingQueue mode and observe arrivals | Queue operations use the bounded blocking queue | To be completed |
| T08 | Counter comparison | Run several requests | Atomic and intentionally unsafe counters are displayed | To be completed |
| T09 | Queue display | Observe incoming requests | Table shows ID, vehicle type, priority, deadline and estimated service | To be completed |
| T10 | Deadlock diagnostic | Invoke the diagnostic if exposed by the current UI/build | JVM thread-management result is reported | To be completed |

**Testing note:** Changing buffer mode while queued requests exist is a known limitation. Drain/stop the queue before changing modes. The current UI does not expose every engine diagnostic as a button.
