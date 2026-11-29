package ClassObjectBasics;

class Calculator1{
	public int add(int a,int b) {
		int result=a+b;
		return result;
	}
	public int add(int a,int b,int c) {
		int result=a+b+c;
		return result;
	}
	public double add(double a,int b) {
		double result=a+b;
		return result;
	}
}

public class MethodOverloading {

	public static void main(String[] args) {
		int x=10;
		int y=20;
		Calculator1 c=new Calculator1();
		int result=c.add(x,y);
		System.out.println("Adding using class "+result);
		int z=30;
		int result1=c.add(x,y,z);
		System.out.println("Adding using class "+result1);
		double a=7.14;
		double result2=c.add(a,x);
		System.out.println("Adding using class "+result2);
	}

}
