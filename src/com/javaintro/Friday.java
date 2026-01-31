package com.javaintro;

public class Friday {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method is started");
	}

	public static void main(String[] args) {
		Friday obj1 = new Friday();
		Friday obj2 = new Friday();
		Friday obj3 = new Friday();
		//nullifying....
		obj1 = null;//null
		//re-assigning...
		obj2=obj3;
		System.gc();
		System.out.println(obj1); //com.javaintro.Friday@79fc0f2f
		System.out.println(obj2); //com.javaintro.Friday@50040f0c
		System.out.println(obj3); //com.javaintro.Friday@2dda6444
        
		
		


		

	}

}
