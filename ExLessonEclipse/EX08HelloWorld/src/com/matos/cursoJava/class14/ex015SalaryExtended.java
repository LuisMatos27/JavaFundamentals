package com.matos.cursoJava.class14;
import java.util.Scanner;

public class ex015SalaryExtended {

	public static void main(String[] args) {
		
		/* This program is supposed to calculate your wages with all the detailed info*/
		
				
		Scanner scan = new Scanner(System.in);
		
		System.out.println("How much you earn per hour? ");
		double hourlyEarning = scan.nextDouble();
		
		System.out.println("How many hours you work per month? ");
		double workingHours = scan.nextDouble();
		
		double grossWage = hourlyEarning * workingHours;
		double socialSecurityTax = grossWage * 0.11;
		double irsTax = grossWage * 0.0232;
		double netWage = grossWage - socialSecurityTax - irsTax;
		
		System.out.println("Gross Salary: " + grossWage + "€\nIRS(2,32%): " + irsTax + "€\nSocial Security(11%): " + socialSecurityTax);
		System.out.println("Net Salary: " + netWage + "€");
		
		scan.close();
		
	}

}
