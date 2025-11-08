public class Tester {
    public static void main(String[] args) {

        ArrayStack<Double> s1 = new ArrayStack<>(2);

        s1.push(23.0);
        s1.push(44.1);
        s1.push(41.2);

        s1.display();
        System.out.println("-----------------------");

        double out = s1.pop();
        System.out.println("Removed element: " + out);

        System.out.println("The last element: " + s1.peek());
        System.out.println("The size of the stack: " + s1.size());
        System.out.println("Check if it is empty: " + s1.isEmpty());
    }
}