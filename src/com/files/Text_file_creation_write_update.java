package com.files;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Text_file_creation_write_update {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f=new File("C:\\Users\\visuv\\OneDrive\\Documents\\lab.txt");
		f.createNewFile();
		System.out.println("file created");
		FileWriter fr=new FileWriter(f);
		fr.write("hello");
		fr.write("\n");
		fr.write("how are u");
		fr.close();
		System.out.println("text created");
		FileReader frd=new FileReader(f);
		int i=frd.read();
		while(i!=-1) {
			System.out.print((char) i);
			Thread.sleep(200);
			i=frd.read();
		}
		frd.close();
		}

}
