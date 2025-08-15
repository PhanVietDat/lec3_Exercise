package ex;
import java.util.Scanner;
public class ex4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first double: ");
        double d1 = sc.nextDouble();
        System.out.print("Enter second double: ");
        double d2 = sc.nextDouble();
        System.out.println("The average is: " + ((d1 + d2) / 2));
    }
    
}
