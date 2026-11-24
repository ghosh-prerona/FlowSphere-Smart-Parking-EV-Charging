package flowsphere;

import java.util.Comparator;
import java.util.List;

public class FCFSStrategy implements SchedulingStrategy {
    @Override public String getName() { return "FCFS (First-Come-First-Served)"; }
    @Override public Request selectNext(List<Request> queue) {
        if (queue.isEmpty()) return null;
        return queue.stream().min(Comparator.comparing(Request::getArrivalTime)).orElse(null);
    }
}
