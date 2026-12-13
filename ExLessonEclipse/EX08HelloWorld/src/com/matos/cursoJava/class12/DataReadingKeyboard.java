package com.matos.cursoJava.class12;

import java.util.Scanner;

public class DataReadingKeyboard {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Insert your full name: ");
		String fullName = scan.nextLine();		
		System.out.println("Your full name is: " + fullName);
		
		System.out.println();
		
		System.out.println("Insert your first name: ");
		String firstName = scan.next();		
		System.out.println("Your first name is: " + firstName);
		
		scan.nextLine(); // Cleans buffer left by "luis matos" wher "matos" is in the buffer
		
		System.out.println();
		
		System.out.println("Insert your age:");
		int age = scan.nextInt();		
		System.out.println("Your age is: " + age);
		
		scan.close();
	}

}
