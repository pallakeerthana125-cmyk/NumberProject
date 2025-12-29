package Resumeprojects;

import java.util.Random;
import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		int lowerBound = 1;
		int upperBound = 100;
		int randomnumber = random.nextInt(upperBound) + lowerBound;
		System.out.println(randomnumber);
		int guess = 0;
		int attempts = 0;
		System.out.println("Welcome to the Number Guessing Game!");
		System.out.println("Guess a number between 1 and 100");
		while (guess != randomnumber) {
			System.out.println("Enter your guess: ");
			guess = scanner.nextInt();
			attempts++;
			if (guess > randomnumber) {
				System.out.println("To high! Try again.");

			} else if (guess < randomnumber) {
				System.out.println("Too low! Try again.");

			} else {
				System.out.println("Congratulations! You guessed the number.");
				System.out.println("Number of attempts:" + attempts);
			}

		}
		scanner.close();
	}
}
