package org.program;

public class StringReverse {
	public static void main(String[] args) {

		String s = "Welcome";
		String res = "";

		for (int i = s.length() - 1; i >= 0; i--) {
			
			char c = s.charAt(i);

			res = res + c;
		}
		System.out.println("String Reverse :"+res);

	}
}

//i=7-1=6 	6<=0t	c=e   res=""+e	      i=6-1=5
          //5<=0t	c=m   res="e"+m	      i=5-1=4
		  //4<=0t	c=o   res="em"+o   	  i=4-1=3
          //3<=0t	c=c   res="emo"+c     i=3-1=2
          //2<=0t	c=l   res="emoc"+l    i=2-1=1
          //1<=0t	c=e   res="emocl"+e   i=1-1=0
          //0<=0t	c=W   res="emocl"+w   i=0-1=-1





