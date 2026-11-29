package ObjectOrientedConcepts;

class A{
	public A() {
		System.out.println("Object Created");
	}
	public void show() {
		System.out.println("In Show method");
	}
}

public class AnonymousObjects {

	public static void main(String[] args) {
		
		A obj; // Creating Reference variable
		obj = new A(); //Assigning object to reference variable by creating it using new.
		
		obj.show();
		
		new A(); // This will also create object but it is stored somewhere in Heap memory.
		//These are called anonymous Objects, We cant re use it.
		
		new A().show(); // using once for a object

	}

}
