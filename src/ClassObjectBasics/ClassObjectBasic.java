package ClassObjectBasics;

//You -> .java file -> JDK -> Javac(Compiler) -> Additional Files and Libraries from JRE -> Bytecode(.class) -> JVM - Execute


class Calculator{
	public Calculator() {
		System.out.println("Inside Constructor of Calculator");
	}
	public int add(int a,int b) {
		int result=a+b;
		return result;
	}
}

public class ClassObjectBasic {

	public static void main(String[] args) {
		
		int x=10;
		int y=20;
		Calculator c=new Calculator();
		int result=c.add(x,y);
		System.out.println("Adding using class "+result);

	}

}
