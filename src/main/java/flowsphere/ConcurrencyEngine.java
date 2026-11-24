package flowsphere;

import java.lang.management.ManagementFactory;
import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

public class ConcurrencyEngine {
    private final RequestBuffer buffer = new RequestBuffer();
    private volatile SchedulingStrategy strategy = new FCFSStrategy();
    private volatile boolean running = false;
    private ExecutorService workerPool;
    private Thread producerThread;
    private final AtomicLong atomicCounter = new AtomicLong(0);
    private volatile long unsafeCounter = 0; // Intentionally unsynchronized for the race-condition demonstration.
    @SuppressWarnings("unused") private final Object resourceA = new Object();
    @SuppressWarnings("unused") private final Object resourceB = new Object();

    public RequestBuffer getBuffer() { return buffer; }
    public AtomicLong getAtomicCounter() { return atomicCounter; }
    public long getUnsafeCounter() { return unsafeCounter; }

    public void setStrategy(SchedulingStrategy strategy) {
        this.strategy = strategy;
        EventBus.getInstance().publish(new SystemEvent("STRATEGY", "Hot-swapped strategy to: " + strategy.getName()));
    }

    public void startEngine(int workerCount) {
        if (running) return;
        if (workerCount < 1) throw new IllegalArgumentException("Worker count must be at least 1.");
        running = true;
        workerPool = Executors.newFixedThreadPool(workerCount);

        for (int i = 0; i < workerCount; i++) {
            final int workerId = i + 1;
            workerPool.submit(() -> {
                while (running && !Thread.currentThread().isInterrupted()) {
                    try {
                        Request req = buffer.fetchRequest(strategy);
                        if (req != null) {
                            EventBus.getInstance().publish(new SystemEvent("WORKER", "Bay " + workerId + " servicing " + req.getRequestId()));
                            Thread.sleep(req.estimateServiceTime() / 2); // Processing simulation
                            atomicCounter.incrementAndGet();
                            unsafeCounter++; // Intentionally non-atomic for race-condition lab
                            EventBus.getInstance().publish(new SystemEvent("WORKER", "Bay " + workerId + " completed " + req.getRequestId()));
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            });
        }

        producerThread = new Thread(() -> {
            int id = 100;
            Random rand = new Random();
            while (running && !Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000);
                    id++;
                    int type = rand.nextInt(3);
                    Request req;
                    if (type == 0) req = new CarRequest("CAR-" + id, rand.nextInt(5) + 1, rand.nextInt(30) + 10);
                    else if (type == 1) req = new EVRequest("EV-" + id, rand.nextInt(5) + 1, rand.nextInt(30) + 10, rand.nextInt(80) + 10);
                    else req = new DeliveryVanRequest("VAN-" + id, rand.nextInt(5) + 1, rand.nextInt(30) + 10);
                    buffer.addRequest(req);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Producer-VehicleArrivals");
        producerThread.start();
        EventBus.getInstance().publish(new SystemEvent("ENGINE", "Engine started with " + workerCount + " active charging bays."));
    }

    public void stopEngine() {
        running = false;
        if (producerThread != null) producerThread.interrupt();
        if (workerPool != null) workerPool.shutdownNow();
        EventBus.getInstance().publish(new SystemEvent("ENGINE", "Engine halted gracefully."));
    }

    public String detectDeadlocks() {
        long[] deadlocked = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
        if (deadlocked != null && deadlocked.length > 0) return "DEADLOCK DETECTED! Thread IDs: " + Arrays.toString(deadlocked);
        return "No Deadlocks Detected.";
    }
}
