import java.util.Scanner;

public class codefile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                int marks = sc.nextInt();

                if (marks < 0 || marks > 100) {
                    System.out.println("Invalid Marks");
                } else if (marks >= 90) {
                    System.out.println("Grade: A");
                } else if (marks >= 75) {
                    System.out.println("Grade: B");
                } else if (marks >= 60) {
                    System.out.println("Grade: C");
                } else if (marks >= 40) {
                    System.out.println("Grade: D");
                } else {
                    System.out.println("Grade: F");
                }
                break;

            case 2:
                int year = sc.nextInt();

                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    System.out.println("Leap Year");
                } else {
                    System.out.println("Not a Leap Year");
                }
                break;

            case 3:
                int a = sc.nextInt();
                char op = sc.next().charAt(0);
                int b = sc.nextInt();

                switch (op) {
                    case '+':
                        System.out.println("Result: " + (a + b));
                        break;

                    case '-':
                        System.out.println("Result: " + (a - b));
                        break;

                    case '*':
                        System.out.println("Result: " + (a * b));
                        break;

                    case '/':
                        if (b == 0) {
                            System.out.println("Division by zero");
                        } else {
                            System.out.println("Result: " + (a / b));
                        }
                        break;

                    case '%':
                        if (b == 0) {
                            System.out.println("Division by zero");
                        } else {
                            System.out.println("Result: " + (a % b));
                        }
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}