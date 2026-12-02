package AdvJava;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class FinallyBlock {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		InputStreamReader in = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(in);
		
		int num = 0;
		int n1 = 0;
		
		/*
		 * try { num = Integer.parseInt(br.readLine()); System.out.println(num); }
		 * finally { br.close(); //Finally block will execute even there is no exception
		 * or exception, It is used to close the resources. System.out.println("bye"); }
		 */
		
		
		try(BufferedReader bro = new BufferedReader(in);){  // Try with resources are Auto closable
			n1 = Integer.parseInt(bro.readLine());
			System.out.println(n1);
		}
	}

}
