package AdvJava;

abstract class Car{ // The class needs to be Abstract for defining abstract methods
	public abstract void drive(); //We can define a method in abstract class and implement in some other class
	public abstract void fly();
	
	public void playMusic() {
		System.out.println("Playing Music.....");
	}
}

abstract class WagonR extends Car{ // if it fails to implement any of the defined methods in Abstract class it also becomes a Abstract class

	
	public void drive() {
		System.out.println("Driving.....");
		
	}
	
}

class UpdatedWagonR extends WagonR{ //This is a Concrete class. -> which extends an Abstract class

	public void fly() {     // You must implement the defined methods in Abstract classes.
		System.out.println("Flying.......");
		
	}
	
}

public class AbstractClass {

	public static void main(String[] args) {
		
		Car obj = new UpdatedWagonR(); // You can't create object for an Abstract class so you need to create object for class which extends it
		obj.playMusic();
		obj.drive();
		obj.fly();

	}

}
