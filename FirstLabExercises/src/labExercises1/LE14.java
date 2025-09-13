package labExercises1;

import java.util.Scanner;

public class LE14 {

	public static void main(String[] args) {
		Scanner keyboard = new Scanner(System.in);
		float x1, x2, y1, y2;
		double distance;
		
		System.out.print ("Enter x1 and y1: ");
		x1 = keyboard.nextFloat();
		y1 = keyboard.nextFloat();
		
		System.out.print ("Enter x2 and y2: ");
		x2 = keyboard.nextFloat();
		y2 = keyboard.nextFloat();
		
		distance = Math.sqrt( Math.pow((x2-x1),2) + Math.pow((y2-y1), 2));
		
		System.out.print("The distance between the two points is: " + distance);
	}

}
