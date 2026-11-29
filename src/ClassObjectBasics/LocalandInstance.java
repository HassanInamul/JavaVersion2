package ClassObjectBasics;

//Local Variables are stored in Stack memory
//Each method has its own stack
//Object reference is also stored in stack memory as address

//Instance or Class variables are stored in Heap memory which belongs to all objects
//Reference Variable or Objects are created in Heap Memory
//The object will contain all the Instance variable of the class and functions or methods of that class

class Calc{
	int num = 5; //num is stored in Object in Heap
	public int add(int a,int b) { // a,b is stored in stack of add()
		int result=a+b; //result is stored in stack of add()
		return result;
	}
}

public class LocalandInstance {

	public static void main(String[] args) {
		int x=10; // x is stored in stack of main()
		int y=20; // y is stored in stack of main()
		Calc c1=new Calc(); // c1 is stored in stack of main() as address, But the actual object is stored in Heap
		Calc c2=new Calc(); // c2 is stored in stack of main() as address, But the actual object is stored in Heap
		int result=c1.add(x,y); // result is stored in stack of main() and it calls add() in c object
		System.out.println("Adding using class "+result);
		c2.num = 10; // We are changing only num of c2, c1.num will not change as it is separate object and num belongs to all objects. 
		System.out.println(c1.num); // Original value
		System.out.println(c2.num); // Changed value
	}

}
