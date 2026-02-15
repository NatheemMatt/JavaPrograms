package org.program;

public class ArrayAscending {

	public static void main(String[] args) {

		int a[] = { 4, 3, 2, 1 };

		System.out.println("Before Sorting Array:");

		for (int i : a) {
			System.out.println(i);
		}

		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] > a[j]) {
					int tem = a[i];
					a[i] = a[j];
					a[j] = tem;
				}
			}
		}
		System.out.println("After Sorting Array:");
		for (int i : a) {
			System.out.println(i);
		}
	}

}
