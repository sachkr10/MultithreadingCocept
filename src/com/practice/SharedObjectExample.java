package com.practice;

public class SharedObjectExample {

	public static Object sharedObject = new Object();;
	public static void main(String[] args) {
		
		Runnable thread1 = () ->{
			System.out.println("Thread 1 Started and its task is to calculate the hashCode of the static object...!");
			System.out.println("The Hash Code by Thread 1 is: "+sharedObject.hashCode());
			
		};
		
		Runnable thread2 = () ->
				{
						System.out.println("Thread 2 Started and its task is to calculate the hashCode of the static object...!");
						System.out.println("The Hash Code by Thread2 is: "+sharedObject.hashCode());
				};

			Thread objThread1 = new Thread(thread1);	
			Thread objThread2 = new Thread(thread2);
			objThread1.start();
			objThread2.start();
			System.out.println("Main Thread Execution Done: "+Thread.currentThread().getName());

	}

}
