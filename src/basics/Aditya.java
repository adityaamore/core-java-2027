import java.util.Scanner;

public class Aditya {
    public static void main(String[] args) {
        System.out.println("Name: Aditya More");
        System.out.println("Class: SY.BTech");
        System.out.println("College: Amrutvahini College Of Engineering, Sangamner");

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter your name:");
            String name = sc.nextLine();

            System.out.println("Enter your age:");
            int age = sc.nextInt();

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);
        }
    }
}
