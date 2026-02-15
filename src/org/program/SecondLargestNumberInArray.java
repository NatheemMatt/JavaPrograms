package org.program;

public class SecondLargestNumberInArray {

	public static void main(String[] args) {

		int[] a = { 10, 110, 350, 450, 50 };
		int largest, secondlargest;

		if (a[0] > a[1]) {
			largest = a[0];
			secondlargest = a[1];
		}

		else {
			largest = a[1];
			secondlargest = a[0];
		}

		for (int i = 2; i < a.length; i++) {
			
			if (a[i] > largest) {
				secondlargest = largest;
				largest = a[i];
			} 
			else if ((a[i] > secondlargest && a[i] != largest)) {
			    secondlargest = a[i];

			}
		}
		
		System.out.println(secondlargest);

	}
}
