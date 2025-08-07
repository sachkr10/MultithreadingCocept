package com.practice;

/*Use Volatile or Synchronized constructs, To fixed the visibilty of the shared resource
If that is the case no need to pick the value of variable from caching store, it will directly pass to the main memory*/
class IsAssessible{
	public  Boolean isAssessible = false;
	public  synchronized Boolean getIsAssessible() {
		return this.isAssessible;
	}
	public synchronized void setIsAssessible(Boolean isAssessible) {
		this.isAssessible = isAssessible;
	}
	
	
}
public class ThefirstProblem {


	public static void main(String[] args) {
		IsAssessible sharedResource = new IsAssessible();
		Runnable r1 = () -> {
	         System.out.println("Thread name: "+Thread.currentThread().getName());
			 System.out.println("Current State: "+Thread.currentThread().getState());
			 try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			 sharedResource.setIsAssessible(true);
			 System.out.println("Thread1 completed Execution and the Value of isAccessible: "+sharedResource.getIsAssessible());
			
		};
       Runnable r2 = ()-> {
    	   
    	  System.out.println("Thread2 starts Execution...!");
    	  //To run the infinite loop till shared resource is null 
    	  while(!sharedResource.getIsAssessible())
    	  {
    		 
    	  }
    	  System.out.println("Thread2 completed Execution and the Value of isAccessible: "+sharedResource.getIsAssessible());
       };
       
       Thread t1 = new Thread(r1);
       Thread t2 = new Thread(r2);
       t1.start();
       t2.start();
	}
      
}
