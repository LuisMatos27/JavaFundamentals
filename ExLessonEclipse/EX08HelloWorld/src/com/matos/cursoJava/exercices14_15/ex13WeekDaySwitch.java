package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex13WeekDaySwitch {

	public static void main(String[] args) {
		/* This program has read a number  1 - x a show the weekday or weekend day accordingly */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type you salary?[1 -Sunday; 2 - Monday 3 - Tuesday");
		int choice = scan.nextInt();

		
		switch (choice) {
		case 1:System.out.println("1 - Sunday");break;
		case 2:System.out.println("2 - Mondday");break;
		case 3:System.out.println("3 - Tuesday");break;
		case 4:System.out.println("4 - Wednesday");break;
		case 5:System.out.println("5 - Thursday");break;
		case 6:System.out.println("6 - Friday");break;
		case 7:System.out.println("7 - Saturday");break;
		default:
			System.out.println("Choose a valid number!");
		}
		scan.close();
	}

}
