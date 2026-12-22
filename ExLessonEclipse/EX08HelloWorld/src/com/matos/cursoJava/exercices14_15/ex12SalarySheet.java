package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex12SalarySheet {

	public static void main(String[] args) {
		/*This program will calculate the net slary of a emplyee and show a detailed slip*/

		
		double irsTax = 0;
	
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type your net hourly?");
		double netHourly = scan.nextDouble();
		
		System.out.println("Type your total working hours?");
		double workHours = scan.nextDouble();
		
		double grossSalary = netHourly * workHours;
		double employerTax = grossSalary * 0.2375;
		double socialSecurity = grossSalary * 0.11;
		
		if (grossSalary <= 900) {
			
			socialSecurity = 0;
		
		}else if(grossSalary <= 1500) {
			irsTax = grossSalary * 0.05;			
			
		}else if(grossSalary <= 2500) {
			irsTax = grossSalary * 0.1;			
			
		}else if(grossSalary > 2500) {
			irsTax = grossSalary * 0.2;			
			
		}
		
		
		double totalDiscounts = irsTax + socialSecurity;
		double netSalary = grossSalary - irsTax - socialSecurity;
		
		System.out.println();
		System.out.printf("%-5s %-20s : € %8.2f%n", "Salário bruto:", "(" + netHourly + " * " +  workHours + ")", grossSalary);
		System.out.printf("%-14s %-20s : € %8.2f%n", "(-) IRS", "(" + (irsTax / grossSalary) * 100 + "%)", irsTax);
		System.out.printf("%-13s %-20s : € %8.2f%n", "(-) Seg Social", "(" + (socialSecurity/ grossSalary) * 100 + ")", socialSecurity);
		System.out.printf("%-12s %-18s : € %8.2f%n", "(-) Employer Tax", "(" + (employerTax / grossSalary) * 100 + ")", employerTax);
		System.out.printf("%-35s : € %8.2f%n", "(-) Total Discounts",totalDiscounts);
		System.out.printf("%-35s : € %8.2f%n", "(-) Net Salary", netSalary);
		
		scan.close();
	}

}
