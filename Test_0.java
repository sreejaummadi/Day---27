package com.codegnan.oop.overriding;

public class Test_0 {

	public static void main(String[] args) {
		Figure f1=new Figure(2.0,3.0);
		f1.area();
		Rectangle r=new Rectangle(4,5);
		System.out.println(r.area());
		Triangle t=new Triangle(4,4);
		System.out.println(t.area());
		//dynamic method dispatch
		f1=r;
		System.out.println(f1.area());
		f1=t;
		System.out.println(f1.area());
	}
}