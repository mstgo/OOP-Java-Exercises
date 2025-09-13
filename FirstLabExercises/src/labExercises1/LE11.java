package labExercises1;

import java.util.Scanner;

public class LE11 {

	public static void main(String[] args) {
		
		System.out.print("Enter amount (from 1-99 cents): ");
		Scanner keyboard = new Scanner(System.in);
		int cents = keyboard.nextInt();
 
		int quarter, dime, nickel, penny;		
		quarter = cents/25;
		cents %= 25;
		
		dime = cents/10; 
		cents %= 10;
		
		nickel = cents/5;
		cents %= 5;
		
		penny = cents;
		
		System.out.print("Your change is \n" 
						+ quarter + " quarter\n" 
						+ dime + " dime\n" 
						+ nickel + " nickel\n" 
						+ penny + " penny\n" );
		keyboard.close();
	}

}
