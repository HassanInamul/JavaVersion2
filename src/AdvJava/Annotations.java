package AdvJava;

class Abc{
	public void showthevalueofthedatainthisclass(){
		System.out.println("In show A");
	}
}
class Bcd extends Abc{

	@Override //It tells the compiler to override the method of superclass
	public void showthevalueofthedatainthisclass() {
		System.out.println("In show B");
	}
	
}

public class Annotations {

	public static void main(String[] args) {
		Bcd obj = new Bcd();
		obj.showthevalueofthedatainthisclass();
	}

}
