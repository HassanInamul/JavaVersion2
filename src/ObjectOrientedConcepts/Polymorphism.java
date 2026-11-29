package ObjectOrientedConcepts;

//Polymorphism means many behaviors based on situations.

// Types - Compile Time Polymorphism (Method Overloading - Decides at compile time which method should be used)
// Run Time Polymorphism (Method Overriding - Decides at runtime which method is used)
// Dynamic Method Dispatch (Run Time Polymorphism) - Irrespective of Type it will call the method of Object Address

class Ab{
	public void show() {
		System.out.println("In A show");
	}
}
class B extends Ab{
	public void show() {
		System.out.println("In B show");
	}
}
class C extends Ab{
	public void show() {
		System.out.println("In C show");
	}
}

public class Polymorphism {

	public static void main(String[] args) {
		
		Ab obj = new Ab(); // Type A and object A - > calls A method
		obj.show();
		obj = new B(); // Type A and object B - > calls B method
		obj.show();
		obj = new C(); // Type A and object C - > calls C method
		obj.show();
	}

}
