package flowsphere;

/** Custom checked exception for FlowSphere errors. */
public class RequestException extends Exception {
    public RequestException(String message) { super(message); }
}
