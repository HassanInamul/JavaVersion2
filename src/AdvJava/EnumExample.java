package AdvJava;

enum LaptopE{ //Enum Laptop with objects
	Macbook(2000),Thinkpad(1500),Surface,Asus(1800);
	
	private int price; // Private variable for each enum
	
	private LaptopE() { //Default Constructor for Enum
		price = 500;
	}

	private LaptopE(int price) { //Parameterized constructor with fields. It is private because object is created inside Enum
		this.price = price;
		System.out.println("Laptop Constructor: "+this.name());
	}

	public int getPrice() { //Getters and Setters
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}
}

public class EnumExample {
	
	public static void main(String args[]) {
		/*
		 * LaptopE lap = LaptopE.Macbook; System.out.println(lap+":"+lap.getPrice());
		 */
		for(LaptopE lap : LaptopE.values()) {
			
			System.out.println(lap+":"+lap.getPrice());
			
		}
		
		}

}
