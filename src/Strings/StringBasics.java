package Strings;

public class StringBasics {

	public static void main(String[] args) {
		
		//Strings are class in Java
		//Strings also use Index concept
		//Strings are Immutable
		
		String str = "Hassan"; //Creating a Pre-defined String object, Object will created automatically
		String str1 = new String(); //Creating an Empty string object which will have blank value
		String str2 = new String("hassan"); //Creating a string object with value passing in constructor
		String str3 = "Hassan"; //Creating a new string str3 with same value as str
		
		System.out.println("Hello "+str); //String concatenation using +
		System.out.println(str2.concat("Stark"));
		System.out.println(str.charAt(3)); //charAt() takes index and prints letter of that index.
		System.out.println(str==str3); //It will be equal because it is same object and has same address
		System.out.println(str.equals(str3)); //It will be equal because it is same object and has same address
		System.out.println(str.hashCode());
		System.out.println(str3.hashCode());
		
		//Strings are stored in String Constant Pool, It will check if same value is present or not every time when it creates a string.
		//If found same, It will use the same address as previous data.
		
		str=str+" Stark"; //Here we are not changing the existing string, we are creating a new object and assigning the address to str.
		System.out.println(str.hashCode());

	}

}
