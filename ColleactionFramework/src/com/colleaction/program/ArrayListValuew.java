package com.colleaction.program;
import java.util.*;

public class ArrayListValuew {
	public static void main(String[] args) {
		ArrayList<String> lst=new ArrayList<String>();
		lst.add("java");
		lst.add("spring");
		lst.add("rest");
		lst.add(null);
		System.out.println(lst);
		
		Iterator<String> i=lst.iterator();
		while(i.hasNext()) {
			
			
			System.out.println(i.next());
//fail fast		lst.add("shahid");
		}
		
		ArrayList<Integer> num=new ArrayList<>();
		num.add(20);
		num.add(10);
		num.add(30);
		num.add(50);
		System.out.println(num);
	}

}
