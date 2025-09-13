package labExercises1;

import java.util.Scanner;

public class LE12 {
 
	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		System.out.print("Enter number between 0 and 1000: ");
		int number, firstDigit, secondDigit, thirdDigit;
		number = keyboard.nextInt();
		
		firstDigit = number / 100;
		secondDigit = (number % 100) / 10;
		thirdDigit = (number % 10);
		
		System.out.println("First Digit:" + firstDigit);
		System.out.println("second Digit:" + secondDigit);
		System.out.print("Third Digit:" + thirdDigit);
		
		
		keyboard.close();

	}

}
