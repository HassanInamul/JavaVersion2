// Thread States : New -> t.start() -> Runnable (Waiting for scheduler to run this thread) -> run() -> Running (Executes in CPU)
// -> Waiting (when you use sleep method) -> Dead (Completed the execution)

// start() = It starts the Thread and make it Runnable
// run() = It runs the thread when scheduler assigns its time.
// wait() = It makes the thread to go to Waiting state.
// notify() = It brings back the thread to Runnable state from Waiting state.
// stop() = It makes the thread to go to Dead state from Runnable or Running state.

package AdvJava;

//Race Condition - A Thread unsafe variable is accessed more than one thread at a time will make the same operation twice and the output will change only once.
// To avoid this we can use Thread safe data types like StringBuilder,Hashtable or use synchronized keyword in method

class Increment{
	
	int count;
	public synchronized void inc() { // The synchronized keyword will make a method accessed only one time by one thread.
		count++;
	}
}

public class RaceCondition {

	public static void main(String[] args) throws InterruptedException {
		
		Increment inc = new Increment();
		
		Runnable obj1 = () -> {
			for(int i=0;i<1000;i++) {
				inc.inc();
			}
		};
		Runnable obj2 = () -> {
			for(int i=0;i<1000;i++) {
				inc.inc();
			}
		};
	
	Thread t1 = new Thread(obj1); 
	Thread t2 = new Thread(obj2);
	
	t1.start();
	t2.start();
	
	t1.join();  // It asks main Thread to wait till other threads complete their executions
	t2.join();
	
	System.out.println(inc.count);

	}

}
