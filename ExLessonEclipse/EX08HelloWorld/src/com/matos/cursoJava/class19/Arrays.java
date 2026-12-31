package com.matos.cursoJava.class19;



public class Arrays {

	public static void main(String[] args) {
		
		double[] temperatures = new double[365];
		temperatures[0] = 31.3;
		temperatures[1] = 32;
		temperatures[2] = 33.7;
		temperatures[3] = 34;
		temperatures[4] = 33.1;
		
		System.out.println("Temperature on first day is:  " + temperatures[0]);
		
		System.out.println("Size of array: " + temperatures.length);
		
		//retrieve value of arrays with loops
		
		for(int i = 0; i < temperatures.length;i++ ) {
			System.out.println("Temperature on first day" + (i + 1)+ " is:  " + temperatures[i]);
		}

		//Enhaced For from Java 5
		for(double temp : temperatures) {
			System.out.println(temp);
		}
	}

}
