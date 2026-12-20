package com.matos.cursoJava.class15;

import java.util.Scanner;

public class switchCase {

	public static void main(String[] args) {
		
		Scanner scan  = new Scanner(System.in);
		
		System.out.println("Type a weekday[1-7]: ");
		int weekDay = scan.nextInt();
				
		
//		if(weekDay == 1) {
//			 System.out.println("Sunday");
//		}else if(weekDay == 2) {
//			System.out.println("Monday");
//		}else if(weekDay == 3) {
//			System.out.println("Tuesday");
//		}else if(weekDay == 4) {
//			System.out.println("Wednesday");
//		}else if(weekDay == 5) {
//			System.out.println("Thursday");
//		}else if(weekDay == 6) {
//			System.out.println("Friday");
//		}else if(weekDay == 7) {
//			System.out.println("Saturday");
//		}else {
//			System.out.println("Invalid Weekday");
//		}
//		scan.close();
		
		/* Switch case is a simple way to check this type of logic ..see below less code complexity*/
		
//		switch(weekDay) {
//		case 1: System.out.println("Sunday");break;
//		case 2: System.out.println("Monday");break;
//		case 3:	System.out.println("Tuesday");break;
//		case 4: System.out.println("Wednesday");break;
//		case 5: System.out.println("Thursday");break;
//		case 6: System.out.println("Friday");break;
//		case 7: System.out.println("Saturday");break;
//		default: System.out.println("Invalid Weekday");
//		
//		scan.close();
		
			
		/* See how much clean and simple code!.. Note: If break command is not present the code will execute all case till finds 
		 * a break or default */
		
		switch(weekDay) {
		case 2: 
		case 3:	
		case 4:
		case 5: 
		case 6: System.out.println("Weekday!");break;
		case 1: 
		case 7: System.out.println("Weekend!");break;
		default: System.out.println("Invalid choice");
		
		scan.close();
		
		}
	}

}
