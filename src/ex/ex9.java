package ex;
import java.util.Scanner;
public class ex9 {
    public static void main(String args[]) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please type a sentence and press Enter:");
            String userSentence = scanner.nextLine();
            System.out.println("You entered the following sentence: \"" + userSentence + "\"");
        }
    }
    
}
