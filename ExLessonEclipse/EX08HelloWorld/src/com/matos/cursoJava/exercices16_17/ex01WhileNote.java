package com.matos.cursoJava.exercices16_17;

import java.util.Scanner;

public class ex01WhileNote {

	public static void main(String[] args) {
		/* This program aims to validate a grade between 0 and 10,
		 repeatedly prompting the user until a valid value is entered. */
		
		//Creating a Scanner object
		Scanner scan = new Scanner(System.in);
		int mark = 0;
		boolean markIsInvalid;
		
		do {
			// 1- Ask a mark between 0 - 10
			System.out.println("Please type a mark between 0 and 10?");
			mark = scan.nextInt();
			
			markIsInvalid = mark < 0 || mark > 10;
			
			if(markIsInvalid) {
				System.out.println(mark + " is an invalid number!");
			}
			
		}while(markIsInvalid);
		
		System.out.println(mark + " is valid number!End...");
		scan.close();

	}

}
