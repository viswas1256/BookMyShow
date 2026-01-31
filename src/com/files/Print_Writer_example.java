package com.files;

import java.io.PrintWriter;

public class Print_Writer_example {

	public static void main(String[] args) throws Exception{
		PrintWriter pr=new PrintWriter("C:\\\\Users\\\\visuv\\\\OneDrive\\\\Documents\\\\durga.txt");
		pr.println(1234);
		pr.println("klkl");
		pr.close();
		System.out.println("main method ended");
	}

}
