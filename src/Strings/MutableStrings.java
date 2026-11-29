package Strings;

public class MutableStrings {

	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer(); //It will have a Buffer memory of 16 spaces
		System.out.println(sb.capacity()); //Empty stringbuffer will have 16 spaces fixed because of buffer memory
		StringBuffer sb1 = new StringBuffer("Hassan"); //It will add the string size with buffer memory
		System.out.println(sb1.capacity()); //22 because Hassan has 6 and buffer has 16 spaces 
		
		System.out.println(sb1.length()); //Length of string
		sb1.append(" Inamul"); // We can append the Data in StringBuffer
		System.out.println(sb1);
		sb1.deleteCharAt(3); // We can delete specific Index Character
		System.out.println(sb1);
		sb1.insert(6, "Syed "); //We can add string in any index no.
		System.out.println(sb1);
		String str = sb1.toString(); // To convert StringBuffer to Strings
		System.out.println(str);
		
	}

}
