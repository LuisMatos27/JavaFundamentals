package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex18DowloadCalc {

	public static void main(String[] args) {
		/* This exercise has to tell how many minutes a download will take*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("How many MB has the file? ");
		int fileSizeMB = scan.nextInt();
		System.out.println("How fast is your interne(10/100mbps)? ");
		int linkSpeed = scan.nextInt();
		
		//transform MB into Mbps
		int fileSizeMbps = fileSizeMB * 8;
		//check how many seconds the file correponde
		double timeOfLink = (double)fileSizeMbps / linkSpeed;
		//Tell  the time
		System.out.println("Your file will take " +(timeOfLink / 60) + " minutes to download");
		
		scan.close();
		
	}

}
