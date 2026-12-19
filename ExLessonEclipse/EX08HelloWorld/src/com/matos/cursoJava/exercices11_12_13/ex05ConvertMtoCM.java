package com.matos.cursoJava.exercices11_12_13;
import java.util.Scanner;

public class ex05ConvertMtoCM {

	public static void main(String[] args) {
		/* This program is has to converts a unity given em meters to CM*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the measure in meters : ");
		double meterMeasure = scan.nextDouble();
		
		double cmMeasesure = meterMeasure * 100;
		
		System.out.println(meterMeasure + "M" + " is " + cmMeasesure + "CM.");

		scan.close();
	}

}
