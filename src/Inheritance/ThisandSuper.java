package Inheritance;

class Parent{
	int num =1;
}
class Child extends Parent{
	int num=2;
	
	public int getNum() {
		int num = 3;
		num = super.num; //This gives the Instance variable of Parent class
		num = this.num; // This gives the instance variable of Child class
		return num; // This Gives priority to Local Variable
	}
}

public class ThisandSuper {

	public static void main(String[] args) {
		
		Child obj = new Child();
		int r1 = obj.getNum();
		System.out.println(r1);
	}

}
