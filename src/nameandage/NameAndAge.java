package nameandage;
import java.util.Scanner;
public class NameAndAge {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        
        int currentYear = 2025;
        int yearAtSixty = currentYear + (60 - age);
        
        System.out.println("Hello " + name + ", you are " + age + " years old!");
        System.out.println("You will turn 60 years old in the year " + yearAtSixty + ".");
    }
    
}
