package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex10MorningAfterNoonNight {

	public static void main(String[] args) {
		/* This program has to ask at what time of the day you study and greet you according*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("What time do you study?[Morning - M | Afternoon - A | Night - N");
		 String studyTime = scan.next().toUpperCase();
		 
		 switch (studyTime) {
		case "M":System.out.println("Good Morning!");break;
		case "A":System.out.println("Good Afternoon!");break;
		case "N":System.out.println("Good Nightn!");break;
		default:System.out.println("Invalid choice!");
		
		}
		
		scan.close();

	}

}
