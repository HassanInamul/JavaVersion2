package AdvJava;

class HassanException extends Exception{  //Creating our own Exception class by extending exception
	public HassanException(String str) {
		super(str); //Passing the message to the constructor of Super class i.e Exception class.
	}
}

public class CustomException {

	public static void main(String[] args) {
		int i=20;
		int j=0;
		
		try {
			j=18/i;
			if(j==0) {
				throw new HassanException("I dont want to print Zero"); //Creating object of the custom Exception
			}
		}
		catch(HassanException e) {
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
