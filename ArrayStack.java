import java.util.Arrays;
import java.util.EmptyStackException;

public class ArrayStack<T> {

    private static final int DEFAULT = 2;
    private int count;
    private T[] data;

    // Constructors
    public ArrayStack() {
        this(DEFAULT);
    }

    public ArrayStack(int initial) {
        count = 0;
        data = (T[]) new Object[initial];
    }
    // Push
    public void push(T element) {
        if (size() == data.length)
            grow();
        data[count] = element;
        count++;
    }

    // Expand capacity
    private void grow() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    // Pop
    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        count--;
        T out = data[count];
        data[count] = null;
        return out;
    }

    // Peek
    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return data[count - 1];
    }

    // Display
    public void display() {
        if (isEmpty())
            throw new EmptyStackException();
        System.out.println("Stack Elements:");
        for (int i = 0; i < count; i++)
            System.out.println(data[i]);
        System.out.println();
    }

    // Check empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Size
    public int size() {
        return count;
    }
}