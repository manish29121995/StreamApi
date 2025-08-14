package com.mannu.stream;

class Singletoclass {
	
	private static Singletoclass INSTANCE;

	public Singletoclass() {
	
	}
	
	public static Singletoclass getInstance() {
		if(INSTANCE==null) 
			INSTANCE= new Singletoclass();
   return INSTANCE;
   
	}

}

public class SingletonTest{
	public static void main(String[] args) {
		SingletonTest st1 = new SingletonTest();
		SingletonTest st2 = new SingletonTest();
		System.out.println(st1.hashCode());
		System.out.println(st2.hashCode());
		System.out.println(st1==st2);
		Singletoclass instance = Singletoclass.getInstance();
		Singletoclass instance2 = Singletoclass.getInstance();
		System.out.println(instance.hashCode());
		System.out.println(instance2.hashCode());
	}
	
}