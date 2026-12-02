package AdvJava;

/*class Loader{   //If class is available it will not throw exception, If not it will throw exception
	static {
		System.out.println("Class Loaded");
	}
}*/

class Exc{
	public void show() throws ClassNotFoundException { // This throws the exception to the method or class which is calling this method.
		System.out.println("In Show");
		Class.forName("AdvJava.Loader"); //This statement might call an Exception hence we are adding throws in the method
	}
}

public class ThrowsKeyword {

	public static void main(String[] args) {
		
		Exc obj = new Exc();
		try {
			obj.show();  // We need to handle the throwed exception with try and catch
		} catch (ClassNotFoundException e) {
			
			System.out.println("The Class is not found :"+e);
		}

	}

}
