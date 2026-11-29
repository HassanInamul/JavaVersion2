package AdvJava;

interface Computer{
	void code();
}

class Laptop implements Computer{
	public void code() {
		System.out.println("Code, Compile, Run....");
	}
}

class Desktop implements Computer{
	public void code() {
		System.out.println("Code, Compile, Run....Faster");
	}
}

class Developer{
	public void writeCode(Computer device) {
		System.out.println("Develping and Building");
		device.code();
	}
}

public class InterfaceExample {

	public static void main(String[] args) {
		
		Computer lap = new Laptop();
		Computer desk = new Desktop();
		
		Developer d1 = new Developer();
		Developer d2 = new Developer();
		
		d1.writeCode(lap);
		d2.writeCode(desk);

	}

}
