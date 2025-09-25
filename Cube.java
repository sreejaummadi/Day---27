package com.codegnan.oop.overriding;

import java.util.Scanner;

public class Cube extends Shape{

	public void calculateVolume() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Size of cube");
		double size=sc.nextDouble();
		double volume =Math.pow(size,3);
		System.out.printf("Volume of Cube : %.2f",volume);
		System.out.println();
	}

}
