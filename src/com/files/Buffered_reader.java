package com.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Buffered_reader {

	public static void main(String[] args) throws IOException {
		FileReader fr=new FileReader("C:\\Users\\visuv\\OneDrive\\Documents\\durga.txt");
		BufferedReader br=new BufferedReader(fr);
		String s=br.readLine();	
		System.out.println(s);
		while(s!=null) {
		System.out.print(s);
		s=br.readLine();
		}
		br.close();
		System.out.println("main method ended");
		
	}

}
