package AdvJava;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorInterface {

	public static void main(String[] args) {
		
		
		List<Integer> nums = new ArrayList<>();
		
		/*
		 * Comparator<Integer> com = new Comparator<Integer>() {
		 * 
		 * @Override public int compare(Integer a, Integer b) { if(a%10 > b%10) { return
		 * 1; } else { return -1; }
		 * 
		 * }
		 * 
		 * };
		 */
		//Collections.sort(nums);
				/*
				 * for(int n : nums) { System.out.println(n); }
				 */
		
		nums.add(56);
		nums.add(37);
		nums.add(29);
		nums.add(41);
		nums.add(65);
		
		List<String>  names = new ArrayList<>();
		
		Comparator<String> com = new Comparator<String>() {

			@Override
			public int compare(String a, String b) { //Our own compare method to make own comparison logic
				if(a.length() > b.length()) {
					return 1; // return 1 to sort
				}
				else {
					return -1; // return -1 to not sort
				}
				
			}
			
		};
		
		names.add("SyedInamulHassan");
		names.add("AshokSahana");
		names.add("Thirumurugan");
		names.add("KumarSanthos");
		names.add("PavanKumar");
		
		Collections.sort(names,com);
		
		for(String n : names) {
			System.out.println(n);
		}
	}

}
