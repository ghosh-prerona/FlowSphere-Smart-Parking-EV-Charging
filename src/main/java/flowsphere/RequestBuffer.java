package flowsphere;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public class RequestBuffer {
    private final List<Request> internalList = new ArrayList<>();
    private final BlockingQueue<Request> blockingQueue = new LinkedBlockingQueue<>(50);
    private volatile boolean useBlockingQueue = false;
    private final int capacity = 50;

    public void setMode(boolean useBlockingQueue) {
        this.useBlockingQueue = useBlockingQueue;
        EventBus.getInstance().publish(new SystemEvent("BUFFER", "Switched buffer mode to: " + (useBlockingQueue ? "BlockingQueue" : "Hand-Coded Synchronized")));
    }

    public void addRequest(Request req) throws InterruptedException {
        if (useBlockingQueue) {
            blockingQueue.put(req);
        } else {
            synchronized (internalList) {
                while (internalList.size() >= capacity) internalList.wait();
                internalList.add(req);
                internalList.notifyAll();
            }
        }
        EventBus.getInstance().publish(new SystemEvent("BUFFER", "Arrived: " + req.getRequestId() + " (" + req.getVehicleType() + ")"));
    }

    public Request fetchRequest(SchedulingStrategy strategy) throws InterruptedException {
        if (useBlockingQueue) return blockingQueue.poll(300, TimeUnit.MILLISECONDS);
        synchronized (internalList) {
            while (internalList.isEmpty()) {
                internalList.wait(300);
                if (internalList.isEmpty()) return null;
            }
            Request next = strategy.selectNext(internalList);
            if (next != null) { internalList.remove(next); internalList.notifyAll(); }
            return next;
        }
    }

    public List<Request> getSnapshot() {
        if (useBlockingQueue) return new ArrayList<>(blockingQueue);
        synchronized (internalList) { return new ArrayList<>(internalList); }
    }

    public int size() {
        if (useBlockingQueue) return blockingQueue.size();
        synchronized (internalList) { return internalList.size(); }
    }
}
