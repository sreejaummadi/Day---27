package com.codegnan.oop.overriding;

import java.util.Scanner;

public class Cuboid {

	public void calculateVolume() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Length of Cuboid");
		double length=sc.nextDouble();
		System.out.println("Width of Cuboid");
		double width=sc.nextDouble();
		System.out.println("Height of Cuboid");
		double height=sc.nextDouble();
		double volume=length*width*height;
		System.out.printf("Volume of Cuboid : %.2f",volume);
	}

}
