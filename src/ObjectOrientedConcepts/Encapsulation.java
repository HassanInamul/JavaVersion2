package ObjectOrientedConcepts;

//Encapsulation - Binding Variables with methods for setting and accessing

class SamePackageSubclass{ //This is for AccessModifiers class
	public int num = 10;
	protected int num4=40;
}

class Human{
	private String name; // Making it private so that no one outside this class directly access the variables
	private int age; // private is used to restrict access of variables or methods
	private String dept;
	private int marks;
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	
	public void setAge(int a) {
		age = a; 
	}
	
	public void setName(String n) {
		name = n;
	}
	
	//We can use IDE inbuilt feature of Generating getters and Setters from source
	
	public String getDept() {
		return dept;
	}
	
	public void setDept(String dept) {
		this.dept = dept;  // this keyword denotes the current object reference
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
}

public class Encapsulation {

	public static void main(String[] args) {
		
		Human obj = new Human();
		obj.setAge(25);
		obj.setName("Hassan");
		obj.setDept("CSE");
		obj.setMarks(477);
		System.out.println(obj.getAge());
		System.out.println(obj.getName());
		System.out.println(obj.getDept());
		System.out.println(obj.getMarks());
	}

}
