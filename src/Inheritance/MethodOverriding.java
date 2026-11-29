package Inheritance;

class MomPhone{
	public void getNumber() { //Same method in parents class
		System.out.println("Mom's Number : 9842599618");
	}
}

class MyPhone extends MomPhone{
	/*
	 * public void getNumber() { // Same method in Child class
	 * System.out.println("My Number : 8074199421"); }
	 */
}

public class MethodOverriding {

	public static void main(String[] args) {
		MyPhone obj = new MyPhone();
		obj.getNumber(); // This will check at the child class at first for the Method name getNumber(), If not found it will check Parents class.
		// If found it will over ride the parent's method and use child's method

	}

}
