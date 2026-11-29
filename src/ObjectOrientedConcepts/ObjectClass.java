package ObjectOrientedConcepts;

import java.util.Objects;

//Every class in Java inherits Object class
//It gives some features like toString(), equals(), hashCode() methods

class Laptop{
	String brand;
	int price;
	
	public String toString() {
		return "brand=" + brand + ", price=" + price;
	}

	public int hashCode() {
		return Objects.hash(brand, price);
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Laptop other = (Laptop) obj;
		return Objects.equals(brand, other.brand) && price == other.price;
	}
	
	
	
}

public class ObjectClass {

	public static void main(String[] args) {
		
		Laptop obj = new Laptop();
		obj.brand = "Lenovo";
		obj.price = 1000;
		
		Laptop obj1 = new Laptop();
		obj1.brand = "Lenovo";
		obj1.price = 1000;
		
		System.out.println(obj);
		System.out.println(obj.hashCode());
		System.out.println(obj1.hashCode());
		System.out.println(obj.equals(obj1));

	}

}
