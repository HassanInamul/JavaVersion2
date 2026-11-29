package Arrays;

class Student{
	int rollNo;
	String name;
	int marks;
}

public class ObjectArray {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.rollNo=101;
		s1.name="Hassan";
		s1.marks=477;
		Student s2 = new Student();
		s2.rollNo=102;
		s2.name="Thiru";
		s2.marks=487;
		Student s3 = new Student();
		s3.rollNo=103;
		s3.name="Santa";
		s3.marks=466;
		
		Student students[] = new Student[3]; //Created an Object Array which can hold Student objects
		students[0]=s1;
		students[1]=s2;
		students[2]=s3;
		
		for(int i=0;i<3;i++) {
			System.out.println(students[i].rollNo);
			System.out.println(students[i].name);
			System.out.println(students[i].marks);
		}
		
		System.out.println("For Each loop");
		
		for(Student s :students) {  // Fetch one value at a time and store in s which is type of Student
			System.out.println("Roll No: "+s.rollNo);
			System.out.println("Name: "+s.name);
			System.out.println("Marks: "+s.marks);
		}
	}

}
