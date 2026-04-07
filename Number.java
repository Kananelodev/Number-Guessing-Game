import java.util.Scanner;

public class Number {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int random = (int)(Math.random() * 100) + 1;

        System.out.println("Guess a number: ");
        int guess = scanner.nextInt();

        while (guess != random) {
           
            
            if (guess > random) {
                System.out.println("Too High");
                System.out.println("Guess a number: ");
                guess = scanner.nextInt();
            } else {
                System.out.println("Too low");
                System.out.println("Guess a number: ");
                guess = scanner.nextInt();
            }
        }

        scanner.close();
    }
}