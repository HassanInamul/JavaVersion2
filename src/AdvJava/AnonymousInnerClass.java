package AdvJava;

class Ab{
	public void show(){
		System.out.println("In A show");
	}
}
abstract class B{ // Creating an Abstract class B and defined show method
	public abstract void show();
}


public class AnonymousInnerClass {

	public static void main(String[] args) {
		
		Ab obj = new Ab() {
			public void show(){  // Anonymous Inner class defined while creating object of a class to override the method without creating a class.
				System.out.println("In New show");
			}
		};
		
		obj.show(); // Overrided from Ab class method show to new definition
		
		B obj1 = new B() {  //Implemented the abstract class using an Inner class and implemented the show method
			public void show(){
				System.out.println("In B(Inner class) show");
			}
		};
		
		obj1.show();

	}

}
