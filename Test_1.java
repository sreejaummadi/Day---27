package com.codegnan.oop.overriding;

import java.util.Scanner;

public class Test_1 {

	public static void main(String[] args) {
		Cube cube=new Cube();
		cube.calculateVolume();
		Cuboid cuboid=new Cuboid();
		cuboid.calculateVolume();
	}

}
