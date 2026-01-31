package com.files;

import java.io.File;
import java.io.IOException;

public class Create_file {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		File f = new File("C:\\Users\\visuv\\OneDrive\\Documents\\durga.txt");
		f.createNewFile();
		System.out.println("main method_started");
	}
}
