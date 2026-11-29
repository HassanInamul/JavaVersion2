package ObjectOrientedConcepts;

//final keyword - Variable, Class, Methods

final class Calc{ //Making class final will prevent it from extending it
	
	public final void show() { //We cant override final methods in sub class
		System.out.println("In Calc Show");
	}
	public void add(int a, int b) {
		System.out.println(a+b);
	}
}

public class FinalKeyword {

	public static void main(String[] args) {
		final int num = 10; // Constant Variable cannot be changed
		//num = 9; //Gives error as it cannot be changed
		System.out.println(num);
		
		Calc c = new Calc();
		c.show();
		c.add(4, 2);
	}

}
