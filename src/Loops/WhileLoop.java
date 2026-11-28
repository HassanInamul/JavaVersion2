package Loops;

public class WhileLoop {

	public static void main(String[] args) {
		int i=1;
		
		while(i<=5) {
			System.out.println("Hi "+i);
			i++;
		}
		System.out.println("Bye "+i);
		
		int j=1;
		
		while(j<=5) {
			System.out.println("Hi "+j);
			int k=1;
			while(k<=5) {
				System.out.println("Hello "+k);
				k++;
			}
			j++;
		}

	}

}
