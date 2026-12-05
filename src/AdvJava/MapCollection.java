package AdvJava;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Set;

//Map Interface is used to implement key,Value pair of Data. It does not come under iterable.
//HashMap is used to implement map Interface
//Values are stored in key and value pairs
//Keys are set, It does not have duplicates
//Values are list it can have duplicates

public class MapCollection {

	public static void main(String[] args) {
		
		//Map<String,Integer> students = new HashMap<String,Integer>();
		Map<String,Integer> students = new Hashtable<String,Integer>(); //we can Hashtable and it is synchronised i.e Thread safe.
		
		students.put("Hassan", 87); //put() is used to insert data with key and value pair inside a map
		students.put("Thiru", 99);
		students.put("Pavan", 78);
		students.put("Santa", 98);
		students.put("Hassan", 99);
		
		System.out.println(students); //Does not allow duplicates
		
		Set<String> keys = students.keySet();
		ArrayList<Integer> values = new ArrayList<Integer>(students.values());
		
		System.out.println(values);
		
		for(String s : keys) {
			System.out.println("Name "+s+" : "+"Marks "+students.get(s)); //get() method is used to get value based on a key
		}

	}

}
