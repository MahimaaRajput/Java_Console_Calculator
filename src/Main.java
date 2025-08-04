import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("------Console Calculator-------");
            System.out.println("Choose an operation(1-5)");
            System.out.println("1: Addition(+)");
            System.out.println("2: Subtraction");
            System.out.println("3: Multiplication");
            System.out.println("4: Division");
            System.out.println("5: Exit");
            int choice = sc.nextInt();
            if (choice == 5) {
                System.out.println("exiting calculator thankyou");
                break;
            }
            System.out.println("enter your 1st number for operation");
            double num1 = sc.nextDouble();
            System.out.println("enter your 2nd number for operation");
            double num2 = sc.nextDouble();
            Java_Console_calculator calculator = new Java_Console_calculator();
            double result = 0;
            switch (choice) {
                case 1:
                    result = calculator.addition(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    result = calculator.subtraction(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    result = calculator.multiplication(num1, num2);
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    result = calculator.division(num1, num2);
                    if (num2 == 0) {
                        throw new ArithmeticException("can not divide a number by zero");
                    }
                    System.out.println("Result: " + result);
                    break;
                default:
                    System.out.println("wrong input please select between 1-5");
            }
        }
        sc.close();
    }
}
