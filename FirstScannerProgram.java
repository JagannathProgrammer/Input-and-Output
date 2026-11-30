
import java.util.Scanner;  // Import Scanner
public class FirstScannerProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  // Create Scanner object
        System.out.println("Enter Your Name: ");  // Display message
        String name = sc.nextLine();   // Take input
        System.out.println("Your Name Is: "+ name);  // Display output
        sc.close();   // Close Scanner
    }
}
