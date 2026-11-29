package ObjectOrientedConcepts;

class Mobile{
	String brand;
	int price;
	static String name; //Static variables are class variables which belongs to all objects
	
	public Mobile() {
		System.out.println("In Constructor block"); //This will be called when objects are created.
	}
	
	static {
		System.out.println("In Static Block"); //This will be called once when java Class loader loads the class
	}
	
	public void show() {
		System.out.println(this.brand+":"+this.price+":"+this.name);
	}
	public static void show1(Mobile obj) { // Static Methods are used only for static variables, If we want to use objects we must pass and accept the object
		System.out.println(obj.brand+":"+obj.price+":"+name);
	}
}

public class StaticKeyword {

	public static void main(String[] args) throws ClassNotFoundException { 
		//main method is static because if it is Non-Static we need to create object of it, But main() is starting point of execution.
		//So without creating object it can't start execution, So we are keeping main as static so it no need for object to run.
		//The file name of java should be the class name which has main method to start the execution.
		
		Class.forName("ObjectOrientedConcepts.Mobile"); // We can use forName() method in Class class to load the class, So that even no object is created, Static block runs
		//use qualified class name
		Mobile obj1 = new Mobile();
		Mobile obj2 = new Mobile();
		
		obj1.brand="Apple";
		obj1.price=1500;
		obj1.name="Smartphone";
		
		obj2.brand="Samsung";
		obj2.price=1700;
		obj2.name="Smartphone";
		
		Mobile.name ="Phone"; // As it is static it will reflect on all objects if we changed for one object
		//Static variables should be called with class type. But mentioning objects also works obj1.name = "Phone";
		System.out.println("Static show");
		Mobile.show1(obj1);
		System.out.println("Non-Static show");
		obj1.show();
		obj2.show();
	}

}
