package com.matos.cursoJava.class16;

public class WhileDoWhile {

	public static void main(String[] args) {
		
		int i = 1; //count or cont
		int max = 10;
		
		System.out.println("Counting till " + max);
		//assess the expressionthan executes
		while(i <= max) {
			System.out.println("Value de i: " + i);
			i++;
		}
		
		System.out.println(i);
		//executes than checks the expression..always executes once
		do {
			i++;
			System.out.println("Value de i: " + i);
		}while(i < 13);
		System.out.println(i);

	}

}
