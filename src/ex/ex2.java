package ex;
import java.util.Scanner; 
public class ex2 { 
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);  
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Please enter your age: ");
        int age = scanner.nextInt();
        System.out.println("Hello " + name + ", you are " + age + " years old.");
        scanner.close();
    } 
    
}
