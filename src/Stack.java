/**
 * A generic stack implementation using an Object array.
 * @param <T> the type of elements stored in this stack
 */
public class Stack<T> {

    private Object[] elements;
    private int top;

    /**
     * Default constructor that creates a stack with a capacity of 10.
     */
    public Stack() {
        this.elements = new Object[10];
        this.top = -1;
    }

    /**
     * Constructor that creates a stack with the given capacity.
     * @param capacity the maximum number of elements the stack can hold
     */
    public Stack(int capacity) {
        this.elements = new Object[capacity];
        this.top = -1;
    }

    /**
     * Pushes an element onto the top of the stack.
     * @param value the element to be pushed
     * @throws StackFullException if the stack is full
     */
    public void push(T value) throws StackFullException {
        if (top == elements.length - 1) {
            throw new StackFullException("Stack is full.");
        }
        elements[++top] = value;
    }

    /**
     * Removes and returns the top element of the stack.
     * @return the top element
     * @throws StackEmptyException if the stack is empty
     */
    public T pop() throws StackEmptyException {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty.");
        }
        T value = (T) elements[top];
        elements[top--] = null;
        return value;
    }

    /**
     * Returns the top element without removing it.
     * @return the top element
     * @throws StackEmptyException if the stack is empty
     */
    public T peek() throws StackEmptyException {
        if (top == -1) {
            throw new StackEmptyException("Stack is empty.");
        }
        return (T) elements[top];
    }

    /**
     * Returns all stack elements concatenated into a semicolon-separated string.
     * @return string representation of the stack
     */
    public String list() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i <= top; i++) {
            result.append(elements[i]);
            if (i < top) {
                result.append(";");
            }
        }
        return result.toString();
    }
}