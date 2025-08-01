package com.javapracties;

import java.util.ArrayList;

public class Test {
	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		          a1.add("Yadagiri");
		          a1.add("Suresh");
		          a1.add("Ramesh");
		          
		System.out.println(a1);
		ArrayList a2 = new ArrayList();
		          a2.add("NTR");
		          a2.add(" Ram Charan");
	               a1.addAll(a2);
		System.out.println(a1);
		a1.add(0,a2);
		System.out.println(a1);

	}

}
