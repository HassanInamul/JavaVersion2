package AdvJava;

enum Status{
	Running, Failed, Pending, Success;
}

public class Enums {

	public static void main(String[] args) {
		
		Status[] all = Status.values();
		Status s = Status.Running;
		
		switch(s) {
		case Running:
			System.out.println("All Good");
			break;
		case Success:
			System.out.println("Completed");
			break;
		case Pending:
			System.out.println("In Queue");
			break;
		case Failed:
			System.out.println("Try Again");
			break;
		}
		
		/*
		 * if(s==Status.Success) { System.out.println("Completed"); } else
		 * if(s==Status.Pending) { System.out.println("In Queue"); } else
		 * if(s==Status.Running) { System.out.println("All Good"); } else {
		 * System.out.println("Try Again"); }
		 */
		
		
		/*
		 * System.out.println(s); System.out.println(s.ordinal());
		 * 
		 * for(Status n:all) { System.out.println(n+":"+n.ordinal()); }
		 */
	}

}
