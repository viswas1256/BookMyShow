package com.serializaton;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class De_serialization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		
		FileInputStream fio2= new FileInputStream("C:\\Users\\visuv\\OneDrive\\Documents\\ser.text");
		
		ObjectInputStream obj2= new ObjectInputStream (fio2);
		
		Serialization sr2 =(Serialization) obj2.readObject();
		System.out.println(sr2.id);
		

	}

}
