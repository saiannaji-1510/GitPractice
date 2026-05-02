
public class JavaPractice {
 class Parent{
	 void display(){
		 System.out.println("parent method");
	 }
	 class Child extends Parent{
	 void display(){
		 System.out.println("child method");
	 }
 }
	 public class Test{
		 public void main(String[] args) {
			 Child obj = new Child();
		        obj.display();
		 }
	 }
 }
}
