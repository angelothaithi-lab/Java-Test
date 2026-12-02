import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        System.out.println("Hello, " + name + "!");
        System.out.println("Your number squared is: " + (number * number));

        scanner.close();
    }
}