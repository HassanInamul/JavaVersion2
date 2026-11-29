package Arrays;

import java.util.Arrays; // Importing Arrays class to work with pre-defined methods

public class ArrayBasics {

	public static void main(String[] args) {
		
		//IndexNums = 0,1,2,3  // Indexing starts with 0 (0-3)
		int nums[] = {3,2,7,5}; //Array of type int with 4 values
		nums[0]=5; // we can change the values in array with same datatype.
		System.out.println(nums[0]); // printing first value
		
		//for loop printing
		for(int i=0;i<4;i++) {
			System.out.print(nums[i]+" ");
		}
		System.out.println();
		
		int nums1[] = new int[4]; // Dynamic int array of size 4 // Default all will be assigned to 0.
		
		//Arrays size is fixed // unchangable the size
		// DataTypes of arrays is fixed
		
		System.out.println(Arrays.toString(nums1)); // will print the array by converting into toString().
		
	}

}
