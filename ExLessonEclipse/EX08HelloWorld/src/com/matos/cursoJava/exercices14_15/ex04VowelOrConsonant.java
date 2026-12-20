package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex04VowelOrConsonant {

	public static void main(String[] args) {
		/* This program should ask the user for a letter and figure is it is a vowel or a consonant.
		 * We will use the switch case since the user can type many letter and its more elegant to use the switch
		 * than the if/else if/else clause*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type a letter:");
		String letter = scan.next().toLowerCase();
		
		switch(letter) {
		case "a":
		case "i":
		case "o":
		case "u": System.out.println("You have typed a Vowel!");break;
		case "b":
		case "e":
		case "c":
		case "d":
		case "f":
		case "g":
		case "h":
		case "j":
		case "k":
		case "l":
		case "m":
		case "n":
		case "p":
		case "q":
		case "r":
		case "s":
		case "t":
		case "v":
		case "w":
		case "x":
		case "y":
		case "z": System.out.println("You have typed a consonant!");break;
		default: System.out.println("Invalid Choice!");
			
		}
		scan.close();

	}

}
