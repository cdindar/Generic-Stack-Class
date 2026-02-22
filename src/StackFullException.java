/**
 * Exception thrown when push() is called on a full stack.
 */
public class StackFullException extends Exception {
    /**
     * Creates a new StackFullException with a default message.
     */
    public StackFullException() {
        super("Stack is full!");
    }

    /**
     * Creates a new StackFullException with a custom message.
     * @param message the detail message
     */
    public StackFullException(String message) {
        super(message);
    }
}