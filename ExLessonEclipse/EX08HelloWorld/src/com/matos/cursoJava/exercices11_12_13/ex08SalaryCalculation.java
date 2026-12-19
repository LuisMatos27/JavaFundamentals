package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex08SalaryCalculation {

	public static void main(String[] args) {
		/* This program has to ask for your salary and worked hours and then show how much you earn*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Hourly rate: ");
		double hourlyRate = scan.nextDouble();
		
		System.out.println("Worked hours: ");
		int workedHours = scan.nextInt();
		
		double salary = hourlyRate * workedHours;
		
		System.out.println("Your salary is: " + salary);
		
		scan.close();

	}

}
