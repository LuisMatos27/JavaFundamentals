package com.matos.cursoJava.class17;


public class forLoopClass {

	public static void main(String[] args) {
		
		for(int i=0;i < 5;i++) {
			System.out.println("I tem valor: " + i);
		}
		
		System.out.println();
		
		for(int i=5;i > 0;i--) {
			System.out.println("I tem valor: " + i);
		}

		System.out.println();
		for (int i = 0, j = 10; i < j; i++,j--) {
			System.out.println("I = " + i + "; j = " + j);
			
		}
		
		//improved loop from java 6 for arrays to come
	}

}
