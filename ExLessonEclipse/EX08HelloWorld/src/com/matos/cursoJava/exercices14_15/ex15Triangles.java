package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex15Triangles {

	public static void main(String[] args) {
		/* This program has to ask for 3 side of a triangle and figure if it is equilateral*/
		
		Scanner scan = new Scanner(System.in);
		
		
		System.out.println("Type the first triangle side?");
		int side1 = scan.nextInt();
		
		System.out.println("Type the second triangle side?");
		int side2 = scan.nextInt();
		
		System.out.println("Type the third triangle side?");
		int side3 = scan.nextInt();
		
		//Check if its Equilateral - No validation if is the sides qualify for a triangle--I assumed the value would be correct for exercises purposes.
		if(side1 == side2 && side2 == side3) {
			System.out.println("This Triangle is equilateral.");
		}else if(side1 == side2 || side2 == side3 || side3 == side1) {
			System.out.println("This Triangle is isosceles.");
		}else{
			System.out.println("This Triangle is Scalene.");
		}
		scan.close();

	}

}
