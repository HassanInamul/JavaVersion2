package AdvJava;

//Comparator is a Functional Interface which can use to override compare method and write our own logic to compare

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
	int age;
	String name;

	public Student(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}
	
}

public class StudentComparator {

	public static void main(String[] args) {
		
		Comparator<Student> co = new Comparator<Student>() { //Creating Comparator object and passing to sort

			@Override
			public int compare(Student a, Student b) {
				if(a.age>b.age) {
					return 1;
				}
				else {
					return -1;
				}
			}
			
		};
		
		//Comparator<Student> co = (a,b) -> a.age > b.age ? 1:-1; //Lambda Expression for Comparator functional Interface
		
		List<Student> studs = new ArrayList<>();
		
		studs.add(new Student(26,"Hassan"));
		studs.add(new Student(18,"Santa"));
		studs.add(new Student(22,"Thiru"));
		studs.add(new Student(30,"Pavan"));
		
		Collections.sort(studs,co); //passing comparator object to do it i our own logic
		
		for(Student s : studs) {
			System.out.println(s);
		}

	}

}
