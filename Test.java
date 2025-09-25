package com.codegnan.oop.overriding;

public class Test {

	public static void main(String[] args) {
		Parent p1 = new Parent();
		p1.propertity();
		p1.marry();
		child c1=new child();
		c1.propertity();
		c1.marry();
		//dynamic method dispatch
		Parent p2=new child();
		p2.propertity();
		p2.marry();

	}

}
