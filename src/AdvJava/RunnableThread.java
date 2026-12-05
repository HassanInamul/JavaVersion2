package AdvJava;

/*class A2 implements Runnable{    //Instead of Extending Thread Class we can implement Runnable Interface to achieve multiple inheritance for a Thread class.
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Hi");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}*/
/*class B2 implements Runnable{ //Instead of Extending Thread Class we can implement Runnable Interface to achieve multiple inheritance for a Thread class.
	public void run() {
		for(int i=0;i<10;i++) {
			System.out.println("Hello");
			try {
				Thread.sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
}*/

public class RunnableThread {

	public static void main(String[] args) {
		
		/*
		 * Runnable obj1 = new A2(); Runnable obj2 = new B2(); // We can create object for those Runnable classes to pass it to the thread class
		 */
		
		Runnable obj1 = () -> {
				for(int i=0;i<10;i++) {
					System.out.println("Hi");
					try {
						Thread.sleep(10);
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			};
		Runnable obj2 = () -> {
			for(int i=0;i<10;i++) {
				System.out.println("Hello");
				try {
					Thread.sleep(10);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		};
		
		Thread t1 = new Thread(obj1); // We create a new Thread object and pass Runnable objects in the constructor
		Thread t2 = new Thread(obj2);
		
		t1.start();
		t2.start();

	}

}
