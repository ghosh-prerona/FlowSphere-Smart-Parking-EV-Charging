package flowsphere;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public class EventBus {
    private static final EventBus instance = new EventBus();
    private final List<Consumer<SystemEvent>> listeners = new CopyOnWriteArrayList<>();
    private EventBus() {}
    public static EventBus getInstance() { return instance; }
    public void register(Consumer<SystemEvent> listener) { listeners.add(listener); }
    public void publish(SystemEvent event) {
        for (Consumer<SystemEvent> listener : listeners) {
            try { listener.accept(event); } catch (Exception ignored) { /* Keep other listeners running. */ }
        }
    }
}
