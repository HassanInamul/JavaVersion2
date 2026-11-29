package ObjectOrientedConcepts;

//Public- Accessed everywhere
//Private - Accessed only in same class
//Protected - Accessed in same class, same package subclass, same package non subclass, different package sub class
//Default - Accessed in same class, same package subclass, same package non-subclass.

class SamePackage extends SamePackageSubclass{
	private int num1 =20;
	int num2 = 30; //Default Access Specifier
	
	public void show() {
		System.out.println(num1); //Private variables can be used only in same class
	}
}

public class AccessModifiers {

	public static void main(String[] args) {
		
		SamePackage obj = new SamePackage();
		
		System.out.println(obj.num); //Public variable can be accessed anywhere
		obj.show();
		//System.out.println(obj.num1); //Private variables cant be accessed
		System.out.println(obj.num2); //Default can be accessed in same package
		System.out.println(obj.num4); //Protected can be accessed in same package sub classes
	}

}
