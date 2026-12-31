package com.matos.cursoJava.exercices19;

public class Ex01CopyingArrayValue {

	public static void main(String[] args) {
		// Create an array A with 5 integer elements.
		// Create another array B of the same type and size,
		// containing the same elements as array A, such that B[i] = A[i].

		
		//Creating vetors/array
		
		int[] vetorA = new int[5];
		int[] vetorB = new  int[5];
		
		//Filling vetorA
		vetorA[0] = 1;
		vetorA[1] = 2;
		vetorA[2] = 3;
		vetorA[3] = 4;
		vetorA[4] = 5;
		
		// Loop through vetorB and assign vetorA values
		for(int i = 0; i < vetorB.length;i++) {
			//Copying values
			vetorB[i] = vetorA[i];
		}
		for(int i = 0; i < vetorA.length;i++) {
			System.out.println("The Value of VetorA on the " + (i+1) + "position is: " + vetorA[i]);
		}
		for(int i = 0; i < vetorB.length;i++) {
			System.out.println("The Value of VetorB on the " + (i+1) + "position is: " + vetorA[i]);
		}
		
		
		
		
		
		
	}

}
