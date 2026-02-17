import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Ask user to enter their age
        // If age is 21 or older they get a paper wrist band
        // if age is under 21 it does nothing
        Scanner in = new Scanner(System.in);

        System.out.println("As you walk into the theater you see a sign.");
        System.out.println("The sign reads: You must be 21 or older and have a paper wrist band to enter!.");
        System.out.println("As it becomes your turn you step up to a kiosk.");
        System.out.print("The kiosk reads: Please enter your age: ");

        if (in.hasNextInt()) {
            int age = in.nextInt();

            if (age >= 21) {
                System.out.println("The machine spits out a paper wrist band.");
                System.out.println("You hear a robotic voice say Enjoy the show!");
            }
        } else {
            String trash = in.next();
        }
    }
}