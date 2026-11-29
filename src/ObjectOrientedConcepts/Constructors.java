package ObjectOrientedConcepts;

public class Constructors {
	int age;
	String name;
	
	//If there is no constructor defined it will have Default Constructors
	//We can create IDE features to create Constructors
	
	public Constructors() {
		System.out.println("Non-Parameterized Constructors");
	}
	
	public Constructors(String name) { //Parameterized Constructor with one value
		this.age = 30;
		this.name = name;
	}

	public Constructors(String name,int age) { //Constructors are friend functions which helps to initialize values.
		System.out.println("Parameterized Constructor");
		this.name = name; //This keyword denotes the current object called by the constructor
		this.age = age;
		
	}

	public static void main(String[] args) {
		Constructors obj = new Constructors("Hassan",24); //It will execute automatically when object gets created.
		Constructors obj1 = new Constructors("Thiru",22); // It will assign values to the Variables
		Constructors obj3 = new Constructors("Santa"); //It will assign 0 or default values to the missed parameter if defined.
		Constructors obj4 = new Constructors();
		System.out.println(obj.name+" : "+obj.age);
		System.out.println(obj1.name+" : "+obj1.age);
		System.out.println(obj3.name+" : "+obj3.age);
	}

}
