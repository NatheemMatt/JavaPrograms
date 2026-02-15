package org.program;

import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateRemoveString {
	public static void main(String[] args) {

		String s = "HelloJava";
		String res = "";

		Set<Character> l = new LinkedHashSet<>();

		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			l.add(c);
		}

		for (Character c : l) {
			res = res + c;
		}
		System.out.println(res);
	}
}


