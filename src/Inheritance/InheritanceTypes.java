package Inheritance;

//Multiple Inheritance (2 Parents 1 child) is not possible in Java as it causes Ambiguity (Confusion) for choosing the same function in both the parent class.

public class InheritanceTypes {

	public static void main(String[] args) {
		VeryAdvCalc obj1 = new VeryAdvCalc(); //MultiLevel Inheritance - CalculatorInherit -> AdvCalcInheit -> VeryAdvCalc
		
		int r3 = obj1.add(4, 5);
		int r4 = obj1.sub(20,10);
		int r5 = obj1.mul(20,10);
		int r6 = obj1.div(20,10);
		double r7 = obj1.power(4,2);
		System.out.println(r3+":"+r4+":"+r5+":"+r6+":"+r7);

	}

}
