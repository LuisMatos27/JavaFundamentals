package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex16PaintingSHop {

	public static void main(String[] args) {
		/* This program has to calculate how much will th epaint cost depending on the square meters*/

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Insert the area in M2: ");
		double area = scan.nextDouble();
		
		double paintLitresNeed = area / 3;
		double canOfPainNeeded = paintLitresNeed / 18;
		double servicePrice = canOfPainNeeded * 80;
		
		System.out.println("To paint " + area + "m2 youll need " + canOfPainNeeded + " cans of paint that costs: " + servicePrice + "€");
		scan.close();
	}

}
