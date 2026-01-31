package com.files;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Read_the_file {

	public static void main(String[] args) throws FileNotFoundException,IOException {
		System.out.println("main method strated");
		File f=new File("C:\\Users\\visuv\\OneDrive\\Documents\\durga.txt");
		FileReader r=new FileReader(f);
		int  i=r.read();
		System.out.println(i);  
		while(i!=-1) {
			System.out.print((char)i);
			i=r.read();
		}
		System.out.println("main method ended");
		r.close();
	}

}
