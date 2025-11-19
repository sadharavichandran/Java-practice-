import java.util.*;
public class operation{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Enter an operator (+, -, *, /):");
        char c=sc.next().charAt(0);
        switch(c){
            case '+':
            System.out.println("Addition: "+(a+b));
            break;
            case '-':
            System.out.println("Subtraction: "+(a-b));
            break;
            case '*':
            System.out.println("Multiplication: "+(a*b));
            break;
            case '/':
            if(b!=0){
            System.out.println("Division: "+(a/b));}
            else{
                System.out.println("Error: Division by zero");
            }
            break;
            default:
            System.out.println("Invalid operator");
        }
    }
}