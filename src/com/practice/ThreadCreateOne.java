package com.practice;

//1. By extending thread class
class MyThread extends Thread{
	@Override
	public void run() {
		System.out.println("Thread1 is Running...!");
	}
}
public class ThreadCreateOne {
    
	public static void main(String[] args) {
		MyThread thread1 = new MyThread();
		thread1.start();
		//lambda Expression
		Thread thread2 = new Thread(() ->{
			System.out.println("Thread 2 is Running...!");
		});
		
		thread2.start();
  //2. Runnable Interface
		Runnable thread3 = ()-> { System.out.println("Thread 3(runnable)is Running...!");
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Thread 3 completed");
		};
		Thread threadObj3 = new Thread(thread3);
		threadObj3.start();
	}

}
