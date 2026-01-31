package com.serializaton;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class Serialization implements Serializable {

	int id = 1;
	String s = "virat";
	transient String pass = "123oo";

	public static void main(String[] args) throws IOException {
		Serialization srl = new Serialization();
		FileOutputStream fo = new FileOutputStream("C:\\Users\\visuv\\OneDrive\\Documents\\ser.text");
		ObjectOutputStream oos = new ObjectOutputStream(fo);
		oos.writeObject(srl);
		oos.close();
		System.out.println("main method ended");
	}

}
