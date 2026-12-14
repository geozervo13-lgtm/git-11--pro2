package gr.aueb.cf.ch1;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello Coding Factory!");
        // Javascript
        System.out.println("welcome to Javascript programming");
        System.out.println("join us and learn Java!");
        System.out.println("I am the best programmer");
    }

    public static void sayHello(String message) {
        System.out.println(message);
    }

    public static int add(int a, int b) {
        return a + b;
    }
    public static int sub(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static int mod(int a, int b) {
        if(b == 0) return 0;
        return a % b;
    }

}

