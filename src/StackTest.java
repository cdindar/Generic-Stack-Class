/**
 * Test class for the generic Stack implementation.
 * Tests an Integer stack and a String stack.
 */
public class StackTest {
    public static void main(String[] args) {

        // --- Integer Stack Test ---
        System.out.println("--- Integer Stack Test ---");
        Stack<Integer> numberStack = new Stack<>(3);
        try {
            // Push three numbers onto the stack
            numberStack.push(10);
            numberStack.push(20);
            numberStack.push(30);
            // Show all elements
            System.out.println("Stack content: " + numberStack.list()); // 10;20;30
            // Peek at top element without removing it
            System.out.println("Peek: " + numberStack.peek()); // 30
            // Pop top element
            System.out.println("Pop: " + numberStack.pop()); // 30
            System.out.println("After pop: " + numberStack.list()); // 10;20
            // Trigger StackFullException by overfilling the stack
            numberStack.push(99);
            numberStack.push(100); // stack is full now
            numberStack.push(101); // must throw StackFullException
        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        // --- String Stack Test ---
        System.out.println("\n--- String Stack Test ---");
        Stack<String> textStack = new Stack<>();
        try {
            // Push three strings onto the stack
            textStack.push("Hello");
            textStack.push("World");
            textStack.push("Generics");
            // Show all elements
            System.out.println("Stack content: " + textStack.list()); // Hello;World;Generics
            // Pop all elements one by one — LIFO order is visible here
            System.out.println("Pop: " + textStack.pop()); // Generics
            System.out.println("Pop: " + textStack.pop()); // World
            System.out.println("Pop: " + textStack.pop()); // Hello
            // Trigger StackEmptyException by popping from empty stack
            textStack.pop();
        } catch (StackFullException | StackEmptyException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
}