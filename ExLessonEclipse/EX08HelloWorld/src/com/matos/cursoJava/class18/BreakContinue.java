package com.matos.cursoJava.class18;

import java.util.Scanner;

public class BreakContinue {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		/*
		System.out.println("Type a number");
		int number1 = scan.nextInt();
		
		System.out.println("Type a limit");
		int max = scan.nextInt();
		
		for(int i = number1; i <= max; i++) {
			
			if(i % 7 == 0) {
				System.out.println("The value of I é: "  + i);
				break;
			}
		}*/

		
		//Go To(bad practice - not used)
		/*
		for(int i = 0; i <= 4; i++) {
			rotulo1: {
				rotulo2:{
					rotulo3:{
						if(i == 1) {
							break rotulo1;
						}
						if(i == 2) {
							break rotulo2;
						}
						if(i == 3) {
							break rotulo3;
						}
						System.out.println("Rotulo3");
					}
					System.out.println("Rotulo2");
				}
				System.out.println("Rotulo1");
			}
			System.out.println(i);
		}
		*/
		
		//continue
		
		System.out.println("Type a number");
		int number1 = scan.nextInt();
		
		System.out.println("Type a limit");
		int max = scan.nextInt();
		
		for(int i = number1; i <= max; i++) {
			
			if(i % 7 == 0) {
				
				continue;
			}
			System.out.println("The value of I é: "  + i);
		}
		
		scan.close();
	}

}
