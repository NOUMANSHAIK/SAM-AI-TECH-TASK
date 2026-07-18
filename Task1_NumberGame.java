
 import java.util.Random;
 import java.util.Scanner;

    public class Task1_NumberGame
    {
        public static void main(String[] args)
        {
            Scanner sc = new Scanner(System.in);
            Random rand = new Random();

            int min = 1, max = 100;
            int target = rand.nextInt(max - min + 1) + min;
            int guess;
            boolean correct = false;

            System.out.println("=== Number Guessing Game ===");
            System.out.println("Guess a number between " + min + " and " + max);

            while (!correct)
            {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess < target)
                {
                    System.out.println("Too Low! Try again.");
                }
                else if (guess > target)
                {
                    System.out.println("Too High! Try again.");
                }
                else
                {
                    System.out.println("Correct! The number was " + target);
                    correct = true;
                }
            }

            sc.close();
        }
    }

