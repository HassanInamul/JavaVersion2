package ObjectOrientedConcepts;

public class Inheritance {

	public static void main(String[] args) {
		//Representing IS A relationship between classes
		//Laptop is a Computer, Fortuner is a Car
		//Inhering the properties of Parent class
		//Reusing the methods and features of Parent or upper class
		CalculatorInherit obj = new CalculatorInherit(); //using a class created in separate file.
		int r1 = obj.add(4, 5);
		int r2 = obj.sub(20,10);
		
		System.out.println(r1+":"+r2);
		
		AdvCalcInherit obj1 = new AdvCalcInherit(); //using Adv class but it should have the features of normal calc.
		//So we will be using extends keyword in AdvCalc to inherit CalculatorInherit
		int r3 = obj1.add(4, 5);
		int r4 = obj1.sub(20,10);
		int r5 = obj1.mul(20,10);
		int r6 = obj1.div(20,10);
		
		System.out.println(r3+":"+r4+":"+r5+":"+r6);

	}

}
