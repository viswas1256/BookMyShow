package com.exception;

import java.io.File;
//import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//import java.nio.file.FileAlreadyExistsException;

public class Read_file {

	public static void main(String[] args) throws IOException, InterruptedException{
		System.out.println("main method started");
		File f = new File("C:\\Users\\visuv\\OneDrive\\Documents\\hello.txt");
		FileReader fr = new FileReader(f);
		int i=fr.read();
		while(i!=-1) {
			System.out.print((char)i);
			i=fr.read();
			Thread.sleep(200);
		}

		System.out.println("main method ended");
		fr.close();
	}
}
