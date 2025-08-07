package com.practice;

class SharedResource{
	private int count;
	public synchronized void increment() {
		count++;
	}
	
	public  int getCount() {
		return count;
	}
}
public class VisibilityIssue {

	public static void main(String[] args) throws InterruptedException {
		SharedResource sharedResource = new SharedResource();
		Runnable r1 = () -> {
				System.out.println("Thread 1 started execution...");
				for(int i =0; i<5000; i++) {
					sharedResource.increment();
				}
				System.out.println("Thread1 ends...!");
		};
		Runnable r2 = () -> {
			System.out.println("Thread2 started execution...");
			for(int i =0; i<5000; i++) {
				sharedResource.increment();
			}
			System.out.println("Thread2 ends...!");
	};
	Thread t1 = new Thread(r1);
    Thread t2 = new Thread(r2);
    t1.start();
    t2.start();
    
    Thread.sleep(5000);
    System.out.println("Count Value: "+sharedResource.getCount());
	}

}
