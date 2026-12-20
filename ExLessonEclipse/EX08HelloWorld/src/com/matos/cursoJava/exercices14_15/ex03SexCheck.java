package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex03SexCheck {

	public static void main(String[] args) {
		/* Thos program has to check which sex is chose and print it or if its invalid alert the user */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the sex[M/F]:");
		String sexChoice = scan.next().toUpperCase();//Read and capitalize it to control user inputm
		
		//Strings in java are immutable so after the user typed the input sexChoice cant be changed
		// ex: sexChoice().toUppercase() --> it will produce a new value "M" or "F" but it wont change sexChoice 
		// is up to you to store this value in a new box or variable
		
		//After having the sex lets check the options , an if was chosen since its still few cases to compare
		
		//Note: String are compared with equals due to the fact they are objects(ref vs content)
		//could be done with char but for knowledge purposes String were used 
		
		if(sexChoice.equals("M")) {
			System.out.println(sexChoice + "- Masculine");
		}else if (sexChoice.equals("F")) {
			System.out.println(sexChoice + "- Feminine");
		}else {
			System.out.println("Invalid Sex Choice.");
		}
		
		scan.close();

	}

}
