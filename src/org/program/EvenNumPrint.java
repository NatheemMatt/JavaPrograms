package org.program;

public class EvenNumPrint {

	public static void main(String[] args) {

		for (int i = 0; i < 10; i++) {
			if (i % 2 == 0) {
				System.out.println(i);
			}
		}

		for (int i = 0; i < 10; i = i + 2) {
			System.out.println(i);
		}

	}

}

//i=0	0<10	0%2==0 t	0	i=0+1=1
//i=1	1<10	1%2==0 f		i=1+1=2
//i=2	2<10	2%2==0 t	2	i=2+1=3
//i=3	3<10	3%2==0 f		i=3+1=4
//i=4	4<10	4%2==0 t	4	i=4+1=5
//i=5	5<10	5%2==0 f		i=5+1=6
//i=6	6<10	6%2==0 t	6	i=6+1=7
//i=7	7<10	7%2==0 f		i=7+1=8
//i=8	8<10	8%2==0 t	8	i=8+1=9
//i=9	9<10	9%2==0 f		i=9+1=10
//i=10  10<10 f
