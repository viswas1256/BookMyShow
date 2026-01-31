package com.files;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Write_the_data {

	public static void main(String[] args)throws IOException {
		System.out.println("main method started");
		File f=new File("C:\\Users\\visuv\\OneDrive\\Documents\\durga.txt");
		FileWriter wr=new FileWriter(f);
		wr.write("hello");
		wr.write(123344);
		wr.close();
	
		System.out.println("main method ended");
	}

}
