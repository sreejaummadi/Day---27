package com.codegnan.oop.overriding;

public class Rectangle extends Figure {
	public Rectangle(double dim1,double dim2) {
		super(dim1,dim2);
	}
	public double area() {
		System.out.println("Area of Rectangle ");
		return dim1*dim2;
	}
}
