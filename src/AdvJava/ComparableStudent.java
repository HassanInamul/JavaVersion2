package AdvJava;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student1 implements Comparable<Student1>{ //Using Comparable interface to give power to the class to write its own compare logic
	int age;
	String name;

	public Student1(int age, String name) {
		super();
		this.age = age;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [age=" + age + ", name=" + name + "]";
	}
	
	public int compareTo(Student1 that) { //Defining the compareTo method to make the object sort by its own logic
		if(this.age>that.age) {
			return 1;
		}
		else {
			return -1;
		}
	}
	
}

public class ComparableStudent {

	public static void main(String[] args) {
		
		List<Student1> studs = new ArrayList<>();
		
		studs.add(new Student1(26,"Hassan"));
		studs.add(new Student1(18,"Santa"));
		studs.add(new Student1(22,"Thiru"));
		studs.add(new Student1(30,"Pavan"));
		
		Collections.sort(studs); // we don't want to pass comparator
		
		for(Student1 s : studs) {
			System.out.println(s);
		}

	}

}
