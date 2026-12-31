package com.matos.cursoJava.exercices16_17;

import java.util.Scanner;

public class Ex02CheckNamePassword {

	public static void main(String[] args) {
		/*
		 * This program aims to validate a username and password,
		 * ensuring they are different and prompting the user
		 * to try again if they match.
		 */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Please type your username");
		String userName = scan.next();
		
		System.out.println("Please type your password:");
		String password = scan.next();
		
		while(userName.equalsIgnoreCase(password)) {
			
			System.out.println("Username and Password cant be the same!");
			
			System.out.println("Please type your username again");
			userName = scan.next();
			
			System.out.println("Please type your password again");
			password = scan.next();
		}
		
		System.out.println("Username and Password set!");
		scan.close();
		

	}

}
