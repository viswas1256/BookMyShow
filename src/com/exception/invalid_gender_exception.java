package com.exception;

 class invalid_gender_exception extends Exception{
	  invalid_gender_exception(String s){
		  super(s);
	  }

}
class invalid_input_exception extends Exception{
	invalid_input_exception(String s){
		super(s);
	}
	
}
class invalid_age_exception extends Exception{
	invalid_age_exception(String s){
		super(s);
	}

}
