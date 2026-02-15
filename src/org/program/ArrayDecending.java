package org.program;

public class ArrayDecending {
	public static void main(String[] args) {

		int a[] = { 10, 22, 35, 46 };

		System.out.println("Before Sorting Array:");

		for (int i : a) {
			System.out.println(i);
		}

		for (int i = 0; i < a.length; i++) {
			
			for (int j = i + 1; j < a.length; j++) {
				
				if (a[i] < a[j]) {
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

//0      1    2     3   
//10  	22    35    46
//22    10    35    46
//35	10    22    46
//46	10	  22    35

//46	22	  10    35
//46	35	  10    22
//46	35	  22	10	






//i=0		0<4t	j=1		1<4t 	a[0]10<a[1]22t	tem=a[0]10		a[0]=a[1]22		a[j]=10   j=2
//					j=2		2<4t 	a[0]22<a[2]35t	tem=a[0]22		a[0]=a[2]35		a[j]=22   j=3
//					j=3		3<4t 	a[0]35<a[3]46t	tem=a[0]35		a[0]=a[3]46		a[j]=35   j=4
//					j=4		4<4f-------------------------------------------------------------------------i=0+1=1

//i=1		1<4t	j=2		2<4t 	a[1]10<a[2]22t  tem=a[1]10      a[1]=a[2]22     a[j]=10   j=3
//					j=3		3<4t	a[1]22<a[3]35t  tem=a[1]22		a[1]=a[3]35		a[j]=22	  j=4
//					j=4		4<4f-------------------------------------------------------------------------i=1+1=2

//i=2		2<4t	j=3		3<4t	a[2]10<a[3]22t	tem=a[2]10		a[2]=a[j]22		a[j]=10   j=4
//                  j=4		4<4f-------------------------------------------------------------------------i=2+1=3
			
//i=3		3<4t	j=4		4<4f-------------------------------------------------------------------------i=3+1=4

//i=4		4<4f

















