# FlowSphere — Smart Parking & EV Charging

A Java Swing desktop simulation of vehicle arrivals and shared parking/charging service capacity. The project demonstrates object-oriented design, request scheduling, producer–consumer coordination, worker threads, synchronization, event-driven UI updates, and a simple race-condition comparison.

> **Scope note:** This is an educational simulation. It does not connect to real parking gates, charger hardware, payment systems, maps, or a live database.

## Requirements

- JDK 17 or newer (includes `java`, `javac`, and `jar`).
- Windows to use the supplied `.bat` scripts. On Linux/macOS, use the shell commands below.
- No third-party Java libraries are required.

## Project structure

```text
FlowSphere-Smart-Parking-EV-Charging/
├── src/main/java/flowsphere/   # Java application source (19 files)
├── docs/
│   ├── Project_Report.pdf      # Project report
│   ├── UML_Class_Diagram.pdf   # Rendered UML overview
│   ├── UML_Class_Diagram.png   # UML preview
│   ├── UML_Class_Diagram.puml  # Editable PlantUML source
│   ├── Declaration_Template.pdf
│   ├── Declaration_Template.md
│   ├── USER_GUIDE.md
│   └── SUBMISSION_CHECKLIST.md
├── test-plan/                  # Manual verification checklist
├── FlowSphere.jar              # Runnable application JAR
├── build.bat                   # Recompile sources and rebuild JAR (Windows)
├── run.bat                     # Launch application (Windows)
├── package-exe.bat             # Optional Windows installer packaging
└── README.md
```

## Run the application

On Windows, double-click `run.bat`, or open Command Prompt in this folder and run:

```bat
run.bat
```

Alternatively, on any OS with a compatible Java runtime:

```bash
java -jar FlowSphere.jar
```

## Rebuild from source

On Windows, run:

```bat
build.bat
```

On Linux/macOS with JDK 17+:

```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes $(find src/main/java -name '*.java')
jar --create --file FlowSphere.jar --main-class flowsphere.FlowSphereApp -C build/classes .
```

Main class: `flowsphere.FlowSphereApp`.

## Dashboard controls

- **Start Engine:** starts the producer and the configured worker pool (the current UI uses three workers).
- **Stop Engine:** interrupts the producer and shuts down the worker pool.
- **Strategy:** selects FCFS, Priority with Aging, or Earliest Deadline First (EDF).
- **Use BlockingQueue Mode:** switches the request buffer implementation used for new operations.
- **Live queue:** displays request ID, vehicle type, priority, deadline, and estimated service time.
- **Event log / counters:** displays system events and processed-request counters.

## Main design elements

| Area | Classes | Purpose |
|---|---|---|
| UI | `FlowSphereApp`, `LiveQueueTableModel`, `ResourceAnimatorPanel` | Swing dashboard, live queue table, resource visualization |
| Engine | `ConcurrencyEngine` | Producer lifecycle, worker pool, request processing, deadlock check |
| Domain | `Request`, `CarRequest`, `EVRequest`, `DeliveryVanRequest`, `VehicleType` | Vehicle request model and estimated service duration |
| Scheduling | `SchedulingStrategy`, `FCFSStrategy`, `PriorityWithAgingStrategy`, `EDFStrategy` | Pluggable request-selection policies |
| Buffering | `RequestBuffer` | Bounded synchronized list and optional `LinkedBlockingQueue` |
| Events | `EventBus`, `SystemEvent` | Publish updates to UI listeners |
| Resources | `Resource`, `ChargingBay`, `RequestException` | Resource abstractions and domain exception |

## Documentation and testing

- `docs/Project_Report.pdf` — abstract, objectives, architecture, workflow, concurrency, scheduling, testing notes, limitations, and conclusion.
- `docs/UML_Class_Diagram.pdf` — rendered class overview; `.puml` is the editable source.
- `docs/Declaration_Template.pdf` — fillable declaration template; replace all blanks before submission.
- `docs/USER_GUIDE.md` — launch and demonstration instructions.
- `docs/SUBMISSION_CHECKLIST.md` — final submission checks.
- `test-plan/Manual_Test_Checklist.md` — tests to perform and record.

## Important implementation notes and limitations

1. The producer generates simulated vehicle arrivals every second; requests are not entered from a persistent user/customer form.
2. The standard synchronized-list buffer uses the selected scheduling strategy. In `BlockingQueue` mode, `poll()` removes requests in FIFO queue order, so the selected scheduling policy is not applied in that mode.
3. Switching buffer modes while requests are waiting can leave requests in the previous buffer. For a reliable demonstration, stop or drain the queue before changing modes.
4. `PriorityWithAgingStrategy` increases the stored priority each time it is evaluated after the waiting threshold; repeated evaluations can therefore compound the increase.
5. The `unsafeCounter` is deliberately non-atomic for a race-condition demonstration. The `AtomicLong` counter is the thread-safe comparison. The unsafe count is not guaranteed to be lower on every run.
6. The dashboard's resource animation derives its displayed utilization from queue length, not from direct measurement of workers or physical charging bays. Treat it as a visual indicator, not actual hardware telemetry.
7. The deadlock checker calls the JVM thread-management API, but the current engine does not deliberately create a deadlock. A “no deadlock” result only describes the threads observed at that instant.
8. `Resource`, `ChargingBay`, and `RequestException` are domain scaffolding and are not currently part of the main request-processing path.
9. The application is a simulation and does not implement real charger power allocation, parking-slot reservation, billing, authentication, or database persistence.

**Before submission:** complete the declaration, run the manual checklist, and verify the application on the computer used for evaluation.
