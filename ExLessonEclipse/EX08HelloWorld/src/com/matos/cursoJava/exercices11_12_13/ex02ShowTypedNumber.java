package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex02ShowTypedNumber {

	public static void main(String[] args) {
		/* This program has the objective to ask the user for a number and then show the number typed by the user
		 * This program will need to use the java API class calling the Scanner class in order to read what the
		 *  user has typed */
		
		//Declaring the object that has ability to read user input
		Scanner scan = new Scanner(System.in);
		
		//Asking the user to insert  a number
		System.out.println("Insert a Number:");
		//After the user has type whatever has read must go to a space in memory
		int number = scan.nextInt();
		
		//Now that the number has read from the user and saved in memory i can show it 
		System.out.println("The number that the user inserted was: " + number);
		
		//Closing the object so resources are free
		scan.close();

	}

}
