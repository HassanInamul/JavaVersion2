package Basics;

public class CoreJavaBasics {

	public static void main(String[] args) {
		
		System.out.println("Variables");
		
		int x=10;
		int y=20;
		int result=x+y;
		System.out.println(result);
		
		//Primitive
		//Integer - byte,short,int,long
		//Float - double, float
		//Character - char
		//Boolean - boolean
		
		byte a = 127;
		short s = 558;
		long l = 56785l;
		
		float f = 23.45f;
		double d = 7.14;
		
		char c = 'k';
		boolean b = true;
		
		System.out.println(a+" "+s+" "+l+" "+f+" "+d+" "+c+" "+b);
		
		System.out.println("Literals");
		
		int n = 0b101;
		int h = 0x7e;
		int m = 10_00_00_000;
		
		double in = 56;
		double ep = 12e10;
		
		System.out.println(n+" "+h+" "+m);
		System.out.println(in+" "+ep);
		
		char ch = 'a';
		System.out.println(ch);
		ch++;
		System.out.println(ch);
		
		System.out.println("Type Conversion and Casting");
		
		byte by = 127;
		int num = 12;
		num = by; //Implicit Conversion - Vice versa will give error
		by = (byte)num; //Explicit Conversion
		
		System.out.println(num+" "+by);
		float pi = 7.14f;
		int pie = (int)pi;
		
		System.out.println(pi+" "+pie);
		
		byte x1 = 10;
		byte y1 = 30;
		int result1 = x1*y1; // Type Promotion
		
		System.out.println(result1);
		
		//Operators
		
		System.out.println("Arithmetic Operators");
		
		int num1 = 7;
		int num2 = 5;
		
		System.out.println(num1+num2);
		System.out.println(num1-num2);
		System.out.println(num1*num2);
		System.out.println(num1/num2);
		System.out.println(num1%num2);
		num1+=2;
		System.out.println(num1);
		
		num1++;
		System.out.println(num1);
		num1--;
		System.out.println(num1);
		
		int r = num1++; //increment first and fetch = 9 becomes 10
		System.out.println(r);
		
		int r3 = ++num1; //fetch first and Increment = 10 becomes 11
		System.out.println(r3);
		
		System.out.println("Relational Operators True or False");
		
		//<,>,==,!=
		
		int a1 = 6;
		int a2 = 5;
		
		System.out.println(a1<a2);
		System.out.println(a1>a2);
		System.out.println(a1<=a2);
		System.out.println(a1>=a2);
		System.out.println(a1==a2);
		System.out.println(a1!=a2);
		
		System.out.println("Logical Operators");
		
		//AND &&   OR ||  NOT !
		
		//If both are true = && True || True 
		//If 1 true and 1 false = && False || True
		//If both are false = && False || False
		
		System.out.println(a1>a2 && a1<=a2); // if first is true still it checks second
		System.out.println(a1>a2 || a1==a2); // if first itself true it will not check second
		boolean not = true;
		System.out.println(!not); // reverse the boolean
		

	}

}
