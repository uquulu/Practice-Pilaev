import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1;
        int attempts = 0;
        int guess;

        System.out.println("Вгадай число від 1 до 100!");

        do {
            System.out.print("Введіть ваше число: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess < numberToGuess) {
                System.out.println("Загадане число більше!");
            } else if (guess > numberToGuess) {
                System.out.println("Загадане число менше!");
            } else {
                System.out.println("Вітаю! Ви вгадали число з " + attempts + " спроб.");
            }
        } while (guess != numberToGuess);
    }
}