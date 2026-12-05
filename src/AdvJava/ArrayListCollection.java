
//Iterable interface is an Interface which uses Iterable values
//Collection API - Its a Concept where we use Collection data types for creating Dynamic collections
//Collection Interface - It has many methods for Collections implements Iterable
//Collections Class - It is a class implements Collection Interface.


package AdvJava;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ArrayListCollection {

	public static void main(String[] args) {
		
		
		//Collection<Integer> nums = new ArrayList<Integer>();
		//ArrayList is a Class implements List Interface, Hence List has methods which can be useful to work with indexes
		List<Integer> nums = new ArrayList<Integer>();
		
		nums.add(5);
		nums.add(10);
		nums.add(15);
		nums.add(20);
		nums.add(25);
		
		//System.out.println(nums);
		
		/*
		 * for(int n : nums) { System.out.println(n); }
		 */
		
		System.out.println("Length "+nums.size()); //nums.size() gives the Length of the List 
		
		System.out.println("Index of 15 "+nums.indexOf(15)); //nums.indexOf() will give value based on index
		
		for(int i = 0;i<nums.size();i++) {
			System.out.println(nums.get(i)); //nums.get() will get the value based on Index
		}
	}

}
