import java.util.*;

public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How many numbers you want?");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Choose an operation:");
        System.out.println("+  for Addition");
        System.out.println("-  for Subtraction");
        System.out.println("*  for Multiplication");
        System.out.println("/  for Division");

        char op = sc.next().charAt(0);

        switch (op) {

            case '+':
                int sum = 0;
                for (int x : arr) {
                    sum += x;
                }
                System.out.println("Addition = " + sum);
                //break;

            case '-':
                int sub = arr[0];
                for (int i = 1; i < n; i++) {
                    sub -= arr[i];
                }
                System.out.println("Subtraction = " + sub);
                //break;

            case '*':
                int mul = 1;
                for (int x : arr) {
                    mul *= x;
                }
                System.out.println("Multiplication = " + mul);
                //break;

            case '/':
                double div = arr[0];
                for (int i = 1; i < n; i++) {
                    if (arr[i] == 0) {
                        System.out.println("Error: Division by zero");
                        return;
                    }
                    div /= arr[i];
                }
                System.out.println("Division = " + div);
                //break;

            default:
                System.out.println("Invalid Operator");
        }
    }
}
