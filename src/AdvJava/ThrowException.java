package AdvJava;

public class ThrowException {

	public static void main(String[] args) {
		
		int i=18;
		int j=0;
		
		try {
			j=18/i;
			if(j==0) {
				throw new ArithmeticException("I dont want to print Zero"); //Using throw keyword we will throw the exception object by creating it with custom message in Constructor.
			}
		}
		catch(ArithmeticException e) {
			j=18/1;
			System.out.println("Thats the Default output "+e);
		}
		catch(Exception e) {
			System.out.println("Something went wrong "+e);
		}
		System.out.println(j);
		System.out.println("Bye");

	}

}
