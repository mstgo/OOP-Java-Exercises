package labExercises1;

import java.util.Scanner;

public class LE13 {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		float weight, height, age;
		double bmrMan, bmrWoman;
		int numChocolateMan, numChocolateWoman;
		
		System.out.print("BMR CALCULATOR FOR MEN AND WOMEN: \n");
		
		System.out.print("Enter your weight in pounds: ");
		weight = keyboard.nextFloat();
		 
		System.out.print("Enter your height in inches: ");
		height = keyboard.nextFloat(); 
		
		System.out.print("Enter your age in years: ");
		age = keyboard.nextInt();
		
		bmrWoman = 665 + (4.3*weight) + (4.7*height) - (4.7*age); 
		bmrMan = 66 + (6.3*weight) + (12.9*height) - (6.8*age); 
		
		numChocolateWoman = (int)bmrWoman/230;
		numChocolateMan = (int)bmrMan/230;
		
		//System.out.println(bmrWoman);
		//System.out.println(bmrMan);
		System.out.println("Number of chocolate bars for a woman: " + numChocolateWoman);
		System.out.print("Number of chocolate bars for a man: " + numChocolateMan);
		

		

	}

}
