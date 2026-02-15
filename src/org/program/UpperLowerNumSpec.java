package org.program;

public class UpperLowerNumSpec {

	public static void main(String[] args) {

		String s = "JavaClass123@gmail.com";
		int upperCount = 0;
		int lowerCount = 0;
		int digitCount = 0;
		int specialCount = 0;

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (c >= 65 && c <= 90) {
				upperCount++;
			} else if (c >= 97 && c <= 122) {
				lowerCount++;
			} else if (c >= 48 && c <= 57) {
				digitCount++;
			} else {
				specialCount++;
			}
		}
		System.out.println("UpperCount :" + upperCount);
		System.out.println("LowerCount :" + lowerCount);
		System.out.println("DigitalCount :" + digitCount);
		System.out.println("SpecialCount :" + specialCount);

	}

}
