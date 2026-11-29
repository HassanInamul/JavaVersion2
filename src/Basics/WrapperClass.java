package Basics;

//For Every primitive data types we have Wrapper Class for Object Implementations of primitive data types.

public class WrapperClass {

	public static void main(String[] args) {
		
		int num = 8;
		Integer num1 = num; //AutoBoxing primitive to wrapper
		System.out.println(num1);
		
		int num2 = num1.intValue(); //AutoUnboxing - wrapper to primitive
		System.out.println(num2);
		
		String str="12";
		
		System.out.println(Integer.parseInt(str)*10); //getting integer from string
	}

}
