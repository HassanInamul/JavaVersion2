package AdvJava;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class UserInput {

	public static void main(String[] args) throws IOException {
		
		System.out.println("Enter a number: ");
		
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		
		System.out.println(num);
		
		//Older days
		/*
		 * InputStreamReader read = new InputStreamReader(System.in); BufferedReader bf
		 * = new BufferedReader(read);
		 * 
		 * int num = Integer.parseInt(bf.readLine());
		 * 
		 * System.out.println(num);
		 * 
		 * bf.close();
		 */
		
		// Very Older days
		//int num =System.in.read(); //This will return the Ascii value for the number, only read one character at a time.
		
		//System.out.println(num - 48); //ASCII value of 0 is 48 hence we are subtracting it

	}

}
