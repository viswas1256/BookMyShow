package com.exception;

import java.io.File;

public class File_Creation {

	public static void main(String[] args) {
		System.out.println("main method started");
		try {
			File f = new File("C:\\Users\\visuv\\OneDrive\\Documents\\hello.txt");
			f.createNewFile();
		} catch (Exception e) {
				System.out.println("unknown path");
		}
		System.out.println("main method ended");
	}
}
