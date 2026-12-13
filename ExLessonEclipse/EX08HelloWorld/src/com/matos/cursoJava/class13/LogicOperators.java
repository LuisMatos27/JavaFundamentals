package com.matos.cursoJava.class13;

public class LogicOperators {

	public static void main(String[] args) {
		// [// & | ^ ]   [ || && !]

		int value1 = 1;
		int value2 = 2;
		
		boolean result1 = (value1 == 1) && (value2 == 2);
		System.out.println("Value1 is 1 AND Value2 is 2? : " + result1);
		
		boolean result2 = (value1 == 1) || (value2 == 2);
		System.out.println("Value1 is 1 OR Value2 is 2? : " + result2);
		
	}

}
