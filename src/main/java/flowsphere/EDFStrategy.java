package flowsphere;

import java.util.Comparator;
import java.util.List;

public class EDFStrategy implements SchedulingStrategy {
    @Override public String getName() { return "Earliest Deadline First (EDF)"; }
    @Override public Request selectNext(List<Request> queue) {
        if (queue.isEmpty()) return null;
        return queue.stream().min(Comparator.comparingInt(Request::getDeadlineSeconds)).orElse(null);
    }
}
