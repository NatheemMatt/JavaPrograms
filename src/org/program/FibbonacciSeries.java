package org.program;

public class FibbonacciSeries {
	public static void main(String[] args) {

		int a = 0;
		int b = 1;

		System.out.println(a);
		System.out.println(b);

		for (int i = 1; i <= 10; i++) {
			int c = a + b;
			System.out.println(c);
			
			a=b;
			b=c;
		}
	}
}
//0
//1
//i=1	1<=10t	c=0+1=1	 a=1	b=1 	i=1+1=2
//i=2	2<=10t	c=1+1=2	 a=1	b=2 	i=2+1=3
//i=3	3<=10t	c=1+2=3	 a=2	b=3 	i=3+1=4
//i=4	4<=10t	c=2+3=5	 a=3	c=5		i=4+1=5
//i=5	5<=10t	c=3+5=5	 a=3	c=5		i=4+1=5



