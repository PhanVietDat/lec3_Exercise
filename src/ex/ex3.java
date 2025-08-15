package ex;
import java.util.Scanner; 
public class ex3 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter first integer: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second integer: ");
        int num2 = sc.nextInt();
        System.out.println("The sum is: " + (num1 + num2));
    }
}
