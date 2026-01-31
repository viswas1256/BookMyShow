package com.arrays;

import java.util.Scanner;

public class Tic_Game {
	static char[][] arr = { { ' ', ' ', ' ' }, { ' ', ' ', ' ' }, { ' ', ' ', ' ' } };
	static char charr = 'X';

	static void box() {
		for (int i = 0; i < arr.length; i++) {
			System.out.println("-----------");
			for (int j = 0; j < arr.length; j++) {
				System.out.print("| " + arr[i][j] + " ");
			}
			System.out.println();
		}
	}

	static boolean iswinner() {
		for (int i = 0; i < arr.length; i++) {
			if (arr[0][i] == charr && arr[1][i] == charr && arr[2][i] == charr) {
				return true;
			}
			if (arr[i][0] == charr && arr[i][1] == charr && arr[i][2] == charr) {
				return true;
			}
			if (arr[0][0] == charr && arr[1][1] == charr && arr[2][2] == charr ) {
				return true;
			}
			if (arr[0][1] == charr && arr[1][1] == charr && arr[2][0] == charr ) {
				return true;
			}
		}
		return false;
	}
	static boolean istie() {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[i][j]==' ') {
					return false;
				}
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while (true) {
			box();
			System.out.println("enter "+charr+" choice");
		    System.out.println("enter row");
		    int row=sc.nextInt();
		    System.out.println("enter col");
		    int col=sc.nextInt();
		    arr[row][col]=charr;
		    if(row<0||row>2||col<0||col>2||arr[row][col]==' ') {	
		    		System.out.println("invalid enter");
		    		continue;
		    }
		    if(iswinner()) { 
		    		System.out.println(charr+ "is winner");
		    		break;
		    }
		    if(istie()) {
		    		System.out.println("its a tie");
		    		break;
		    }
		    else {
		    charr=charr=='X'?'O':'X';
		}

	}
	}
}