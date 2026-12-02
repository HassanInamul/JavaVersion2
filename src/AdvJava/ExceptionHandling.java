package AdvJava;

public class ExceptionHandling {

	public static void main(String[] args) {
		int i=9;
		int j=0;
		int nums[] = new int[5];
		String str=null;
		
		
		try {
			j=18/i;
			System.out.println(str.length());
			System.out.println(nums[1]);
			System.out.println(nums[6]);
		}
		catch(ArithmeticException e) {
			System.out.println("Dont divide by 0. "+e);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Value Goes beyond array size"+e);
		}
		catch(Exception e) {
			System.out.println("Something went wrong "+e);
		}
		System.out.println(j);
		System.out.println("Bye");
	}
}
