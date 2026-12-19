package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex14FishValueCalculator {

	public static void main(String[] args) {
		/* This program allow joao to controls the rentability of his work*/
		
		int maxFishWeight = 50;
		int fine = 4;
		double fineValue = 0;
		double excessWeight = 0;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Whats the total fish weight? ");
		double fishWeight = scan.nextDouble();
		
		if(fishWeight < maxFishWeight) {
			System.out.println("Excess Weight: " + excessWeight);
			System.out.println("Fine Value: " + fineValue + "$");
						
		}else {
			excessWeight = fishWeight - maxFishWeight;
			System.out.println("Excess Weight: " + excessWeight);
			fineValue = excessWeight * fine;
			System.out.println("Fine Value: " + fineValue + "$");
		}
		scan.close();

	}

}
