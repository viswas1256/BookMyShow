package com.arrays;

public class Marks_round {

	public static void main(String[] args) {
		int sum = 0;
		int avg = 0;
		int[] arr = {71,86,92,93,99};
		int temp = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 10 > 5) {
				temp = arr[i] / 10;
				arr[i] = temp * 10 + 10;
			} else if (arr[i] % 10 <= 5) {
				temp = arr[i] / 10;
				arr[i] = temp * 10;

			}

		}
		for(int a:arr) {
			System.out.print(a+" ");
			sum+=a;
		}
		System.out.println();
		avg=sum/arr.length;
		System.out.println(sum);
		System.out.println("avg is :"+avg);

	}

}
