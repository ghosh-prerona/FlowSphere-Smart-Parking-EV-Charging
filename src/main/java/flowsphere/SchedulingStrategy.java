package flowsphere;

import java.util.List;

public interface SchedulingStrategy {
    String getName();
    Request selectNext(List<Request> queue);
}
