package AdvJava;

class A{
	public void show() {
		int num;
		System.out.println("In Show A");
	}
	static class B{ // Inner class - Class inside a class. If it is Non-static class we need object of outer class to create object of inner class.
		//So mostly inner classes are static. We can't make a outer class static.
		public void config(){
			System.out.println("In config B");
		}
	}
}

public class InnerClass {

	public static void main(String[] args) {
		A obj = new A(); // object creation of outer class
		obj.show();
		//A.B obj1 = obj.new B(); // To create object of inner class we need object of outer class first and the type should be outer.inner
		A.B obj1 = new A.B(); // if it is a static class we dont need object of outer class.
		obj1.config();

	}

}
