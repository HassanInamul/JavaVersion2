package ConditionalStatements;

public class Conditionals {

	public static void main(String[] args) {
		
		int age=18;
		
		if(age>=18) {
			System.out.println("Eligible to Vote "+age);
		}
		else {
			System.out.println("Not eligible to vote "+age);
		}
		
		
		int x=8;
		int y=7;
		int z=10;
		
		if(x>y && x>z) {
			System.out.println("x is greater");
		}
		else if(y>z) {
			System.out.println("y is greater");
		}
		else {
			System.out.println("z is greater");
		}
		
		int age1=28;
		boolean voter_id = false;
		if(voter_id) {
			if(age1>=18) {
				System.out.println("Eligible to Vote "+age);
			}
			else {
				System.out.println("Not eligible to vote "+age);
			}
		}
		else {
			System.out.println("Not eligible to vote because no voter id "+age);
		}
		
		int n=5;
		boolean is_even=false;
		
		if(n%2==0) {
			is_even=true;
		}
		else {
			is_even = false;
		}
		
		System.out.println(is_even);
		
		boolean is_even_t = n%2==0 ? true : false; // Terenary Operator
		
		System.out.println(is_even_t);
		
	}

}
