/**
 * Exception thrown when an operation requires elements
 * but the stack is empty.
 */
public class StackEmptyException extends Exception {
    /**
     * Creates a new StackEmptyException with a default message.
     */
    public StackEmptyException() {
        super("Stack is empty!");
    }

    /**
     * Creates a new StackEmptyException with a custom message.
     * @param message the detail message
     */
    public StackEmptyException(String message) {
        super(message);
    }
}