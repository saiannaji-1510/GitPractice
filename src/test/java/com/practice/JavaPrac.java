package com.practice;

public class JavaPrac {
   class Parent{
	   void display() {
		   System.out.println("Parent Method");
	   }
	   
	   class Child extends Parent{
		   void display() {
		   System.out.println("Child Method");
	   
	   }
		   void show() {
			   super.display();
			   display();
		   }
   }
	   public class Test{
		   public void main (String[] args) {
		   Child child = new Child();
		   child.display();
	   }
}
}
}
