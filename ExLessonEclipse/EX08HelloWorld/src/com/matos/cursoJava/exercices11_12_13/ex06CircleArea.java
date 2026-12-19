package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex06CircleArea {

	public static void main(String[] args) {
		/* This program has to ask for the radius of a circle and calculate the area   */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the radius : ");
		double circleRadius = scan.nextDouble();
		
		double pi = 3.14;
		double circleArea = pi * (circleRadius * circleRadius);
		
		System.out.println("The area of this circle is: " + circleArea + "M2");
		
		scan.close();

	}

}
