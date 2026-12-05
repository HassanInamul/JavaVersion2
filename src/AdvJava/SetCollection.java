package AdvJava;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class SetCollection {
	
	//Set Interface and Class does not allow duplicate values
	//It uses HashSet and TreeSet(sorted) class to Implement it.
	//Set does not uses Indexing

	public static void main(String[] args) {
		
		Set<Integer> nums = new TreeSet<Integer>();
		
		nums.add(5);
		nums.add(10);
		nums.add(15);
		nums.add(20);
		nums.add(5); //It wont allow Duplicate values
		nums.add(10);//It wont allow Duplicate values
		
		/*
		 * System.out.println("Length "+nums.size()); //nums.size() gives the Length of
		 * the List
		 * 
		 * for(int n : nums) { System.out.println(n); }
		 */
		
		//We can use Iterator class method iterator() to create iterator object and work with it
		
		Iterator<Integer> values = nums.iterator();
		
		/*
		 * while(true){ if(values.hasNext()) { System.out.println(values.next()); } else
		 * { break; } }
		 */

		while(values.hasNext()) {
			System.out.println(values.next());
		}
	}

}
