import java.util.Scanner;

class Calculator {
    double a;
    double b;
    String operation;

    double calculate() {

        if (operation.equals("add"))
            return a + b;

        else if (operation.equals("sub"))
            return a - b;

        else if (operation.equals("mul"))
            return a * b;

        else if (operation.equals("div")) {


            if (b == 0) {
                System.out.println("Error: Cannot divide by zero!");
                return 0;
            }

            return a / b;
        }

        else
            return 0;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator c = new Calculator();

        System.out.print("Enter value of a: ");
        c.a = sc.nextDouble();

        System.out.print("Enter value of b: ");
        c.b = sc.nextDouble();

        System.out.print("Enter operation (add, sub, mul, div): ");
        c.operation = sc.next();

        double result = c.calculate();
        System.out.println("Result: " + result);
    }
}
