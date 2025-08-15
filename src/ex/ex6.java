package ex;
import java.util.Scanner;
public class ex6 {
    public static void main(String args[]) {
         try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Please enter your full name: ");
            String fullName = scanner.nextLine();
            System.out.println("Hello, " + fullName + "!");
        
        }
    }
    
}
