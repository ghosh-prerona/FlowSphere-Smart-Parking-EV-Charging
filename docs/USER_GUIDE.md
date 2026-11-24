# FlowSphere — User Guide

## 1. Purpose
FlowSphere is an educational desktop simulation of vehicle arrivals and shared parking/EV-charging service capacity. It is intended to demonstrate Java OOP, scheduling, producer–consumer coordination, worker threads, synchronization, event-driven updates, and race-condition comparison.

## 2. Start the application

### Windows
1. Install JDK 17 or newer.
2. Extract the complete project folder.
3. Double-click `run.bat`, or open Command Prompt in the project folder and execute `run.bat`.

### Any OS with JDK 17+
From the project root:

```bash
java -jar FlowSphere.jar
```

To compile from source on Linux/macOS:

```bash
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes $(find src/main/java -name '*.java')
jar --create --file FlowSphere.jar --main-class flowsphere.FlowSphereApp -C build/classes .
java -jar FlowSphere.jar
```

## 3. Dashboard operation
- **Start Engine:** starts the simulated vehicle-arrival producer and the worker pool.
- **Stop Engine:** interrupts the producer and shuts down workers.
- **Strategy:** selects FCFS, Priority with Aging, or Earliest Deadline First (EDF).
- **Use BlockingQueue Mode:** selects the bounded `LinkedBlockingQueue` buffer for subsequent operations. The alternative is a hand-coded synchronized list buffer.
- **Live Queue:** shows waiting request information, including request ID, vehicle type, priority, deadline, and estimated service time.
- **Event log and counters:** show lifecycle, arrival, worker, and buffer events, alongside the counter comparison.

## 4. Suggested demonstration
1. Launch the dashboard and explain the main panels.
2. Start the engine and wait for several vehicle requests to arrive.
3. Demonstrate FCFS, EDF, and Priority with Aging in synchronized-list mode.
4. Stop the engine and explain the two buffer implementations.
5. Run again and compare the atomic and intentionally unsafe counters.
6. Explain that the deadlock diagnostic checks JVM thread state at the instant it is called; the program does not intentionally create a deadlock.

## 5. Important limitations
- Requests are generated automatically; this is not a live customer registration or parking reservation system.
- BlockingQueue mode removes requests in FIFO order and does not apply the selected scheduling strategy.
- Changing buffer mode while requests are waiting can leave requests in the previous buffer. Stop/drain the system before switching modes.
- Priority aging updates the stored priority during selection; repeated evaluations can compound the increment.
- The resource animation is a queue-derived visual indicator, not live charger/parking-bay telemetry.
- No physical gates, charger hardware, payments, maps, authentication, or database are connected.
