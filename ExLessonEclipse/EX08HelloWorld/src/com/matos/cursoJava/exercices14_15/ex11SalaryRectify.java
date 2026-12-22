package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex11SalaryRectify {

	public static void main(String[] args) {
		/* This program should ask the salary and rectify it based on rules for a salary raise */
		
		Scanner scan = new Scanner(System.in);
		double raise = 0;
		double newSalary =0;
		
		System.out.println("Type you salary?");
		double salary = scan.nextDouble();
		
		if (salary > 0 && salary <= 280.00) {
			raise = salary * 0.2;
			newSalary = salary + raise;
		}else if(salary > 280.00 && salary <= 700.00) {
				raise = salary * 0.15;
				newSalary = salary + raise;
		}else if(salary > 700.00 && salary <= 1500.00) {
			raise = salary * 0.10;
			newSalary = salary + raise;
		}else if(salary > 1500) {
			raise = salary * 0.05;
			newSalary = salary + raise;
		}else {
			System.out.println("Insira um valor positivo de salario ");
		}
		
		System.out.println("Salary before raise: " + salary);
		System.out.println("The raise % was: " + (raise / salary)*100 + "%.");
		System.out.println("The raise was: " + raise);
		System.out.println("Salary after raise: " + newSalary);
		
		scan.close();
	}

}
