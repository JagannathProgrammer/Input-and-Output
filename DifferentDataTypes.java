import java.util.Scanner;

public class DifferentDataTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Age: ");
        int age = sc.nextInt();

        System.out.println("Enter your Mark: ");
        double marks =sc.nextDouble();

        System.out.println("Enter a Character: ");
        char letter = sc.next().charAt(0);

        System.out.println("Enter True or False: ");
        boolean status = sc.nextBoolean();

        System.out.println("Age: "+ age);
        System.out.println("Marks: "+marks);
        System.out.println("Character: "+ letter);
        System.out.println("Status: "+ status);
       sc.close(); 
    }
}
