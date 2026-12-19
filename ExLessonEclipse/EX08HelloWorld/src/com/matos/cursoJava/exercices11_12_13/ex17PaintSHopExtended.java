package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex17PaintSHopExtended {

	public static void main(String[] args) {
		/* This program has to calculate how much will the paint cost depending on the square meters*/

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Insert the area to be painted in M2: ");
		double area = scan.nextDouble();
		
		//tells me how many square meters to paint
		double paintLitresNeeded = (area / 6) * 1.1;
		
		int canOfPaintNeeded = (int)Math.ceil(paintLitresNeeded / 18);
		int gallonsOfPainNeeded = (int)Math.ceil(paintLitresNeeded / 3.6);
		
		double serviceCanPrice = canOfPaintNeeded * 80;
		double serviceGallongPrice = gallonsOfPainNeeded * 25;
		
		//only 18l cans
		System.out.println("To paint " + area + "m2 youll need " + canOfPaintNeeded + " cans of paint that costs: " 
		+ serviceCanPrice + "€");
		
		//only 3,6 gallons
		System.out.println("To paint " + area + "m2 youll need " + gallonsOfPainNeeded 
				+ " gallons of paint that costs: " + serviceGallongPrice + "€");
		
		
		int canMixedNeeded = (int)(paintLitresNeeded / 18);		
		double costMixedCan = canMixedNeeded * 80;
		
		double remainingLitres = paintLitresNeeded - (canMixedNeeded * 18);
		
		int gallonsMixedNeeded =(int) Math.ceil(remainingLitres / 3.6);

		
		double costMixedGallons = gallonsMixedNeeded * 25;
		
		System.out.println("Mixing you need " + canMixedNeeded + " cans and " + gallonsMixedNeeded
				+ " gallons  that cost: " + (costMixedCan + costMixedGallons) + "€");
		
		
		scan.close();
		

	}

}
