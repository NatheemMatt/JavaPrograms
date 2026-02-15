package org.program;

public class ReverseTheNumber {
	public static void main(String[] args) {

		int num = 123456;
		int rem = 0;
		int res = 0;

		while (num > 0) {
			rem = num % 10;
			res = (res * 10) + rem;
			num = num / 10;
		}
		System.out.println("Reverse :" + res);
	}
}
//123456>0t		rem=123456%10---6		res=0*10+6				num=123456/10---12345
//12345>0t		rem=12345%10---5		res=6*10+5=65			num=12345/10---1234
//1234>0t		rem=1234%10---4			res=65*10+4=654			num=1234/10---123
//123>0t		rem=123%10---3			res=654*10+3=6543		num=123/10---12
//12>0t			rem=12%10---2			res=6543*10+2=65432		num=12/10---1
//1>0t			rem=1%10---1			res=65432*10+1=654321	num=1/10---0
//0>0f
