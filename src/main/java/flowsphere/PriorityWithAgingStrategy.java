package flowsphere;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Comparator;

public class PriorityWithAgingStrategy implements SchedulingStrategy {
    @Override public String getName() { return "Priority with Aging"; }
    @Override public Request selectNext(List<Request> queue) {
        if (queue.isEmpty()) return null;
        for (Request r : queue) {
            long waitSecs = Duration.between(r.getArrivalTime(), LocalDateTime.now()).getSeconds();
            if (waitSecs > 5) r.setPriority(r.getPriority() + (int) (waitSecs / 5));
        }
        return queue.stream().max(Comparator.naturalOrder()).orElse(null);
    }
}
