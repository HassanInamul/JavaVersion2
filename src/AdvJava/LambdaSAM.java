package AdvJava;

@FunctionalInterface
interface Sam{
	//void show(int a,int b);
	int add(int a,int b);   //Single abstract Method
}

/*
 * class Bac implements Sam{
 * 
 * @Override public void show() { System.out.println("In Show A");
 * 
 * }
 * 
 * }
 */

public class LambdaSAM {

	public static void main(String[] args) {
		
		//Bac obj = new Bac();
		
		/*
		 * Sam obj = new Sam() {
		 * 
		 * @Override public void show() { System.out.println("In A Show"); } };
		 */
		
		//Sam obj = (int i,int j)-> System.out.println("In A Show "+i+":"+j); //Lambda Expression for functional interface
		
		/*
		 * Sam obj = new Sam() {
		 * 
		 * @Override public int add(int a, int b) { return a+b; }
		 * 
		 * };
		 */
		
		//obj.show(1,2);
		
		Sam obj = (int a, int b) -> a+b; //Lambda Expression for mutiple parameters and return types for a Single abstract method
		
		System.out.println(obj.add(2,3));
		

	}

}
