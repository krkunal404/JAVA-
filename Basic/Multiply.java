import java.util.Scanner;

public class Multiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter the first number:");
        float a = sc.nextFloat();
        System.err.println("Enter the second number:");
        float b = sc.nextFloat();
        float result = a * b;
        System.out.println("The result of " + a + " multiplied by " + b + " is: " + result);
        sc.close();
    }
}
