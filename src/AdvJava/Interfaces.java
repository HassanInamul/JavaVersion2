package AdvJava;

//Interfaces are designs which needs to be implemented with a class.
//You can't create object for Interfaces

interface I{
	
	int age=25; // Every variable in Interface are final and static by default.
	String name="Hassan";
	
	public abstract void show(); //methods in interface are must be public and abstract
	void config(); // By Default its public and abstract
}

interface J{
	void run();
}

interface Z extends J{ //Interface extends Interface and use the inherited methods
	
}

class C implements I,Z{ // We can implement multiple Interfaces

	public void show() {
		System.out.println("In show.....");
		
	}

	public void config() {
		System.out.println("In Config....");
		
	}

	public void run() { //This method is from J interface but Z extends it so need to define it.
		System.out.println("In Run......");
		
	}
	
}

public class Interfaces {

	public static void main(String[] args) {
		C obj = new C();
		obj.show();
		obj.config();
		obj.run();
	}
}
