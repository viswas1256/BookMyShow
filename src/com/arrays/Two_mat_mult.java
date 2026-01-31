package com.arrays;

public class Two_mat_mult {

	public static void main(String[] args) {
	      int [][]arr1 = {
	              {2, 3, 1},
	              {4, 0, 2},
	              {1, 5, 3}
	          };
	          int [][]arr2 = {
	              {1, 2, 3},
	              {0, 1, 4},
	              {5, 6, 0}
	          };

	          int [][]arr3 = new int[arr1.length][arr2[0].length];

	          for (int i = 0; i < arr1.length; i++) {
	              for (int j = 0; j < arr2[0].length; j++) {
	                  for (int k = 0; k < arr2.length; k++) {
	                      arr3[i][j] += arr1[i][k] * arr2[k][j];
	                  }
	              }
	          }

	          System.out.println("Result of Matrix Multiplication:");
	          for (int i = 0; i < arr3.length; i++) {
	              for (int j = 0; j < arr3[0].length; j++) {
	                  System.out.print(arr3[i][j] + " ");
	              }
	              System.out.println();
	          }

	}

}
