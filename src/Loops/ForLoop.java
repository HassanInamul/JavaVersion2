package Loops;

public class ForLoop {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++) {
			System.out.println("Hi "+i);
		}
		System.out.println();
		for(int i=0;i<5;i++) {
			System.out.println("Hi "+(i+1));
		}
		System.out.println();
		for(int i=5;i>=1;i--) {
			System.out.println("Hi "+i);
		}
		System.out.println();
		for(int i=1;i<=5;i++) {
			System.out.println("Day "+i);
			for(int j=1;j<=9;j++) {
				System.out.println("Hour "+(j+8)+"-"+(j+9));
			}
		}
		

	}

}
