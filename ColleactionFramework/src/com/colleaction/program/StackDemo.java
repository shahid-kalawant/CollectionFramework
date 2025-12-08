package com.colleaction.program;

import java.util.Collections;
import java.util.Iterator;
import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack<String> s=new Stack<String>();
		
		s.push("s"); //frist in 
		s.push("h");
		s.push("a");
		s.push("h");
		s.push("i");
		s.push("d");
		s.push("s"); //doublicate value allowed
		s.push(null);// null value allowed
		
		
		System.out.println(s);
		
		System.out.println(s.get(3));
		System.out.println(s.pop());
		System.out.println(s);
		
		Iterator<String> i=s.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
//			s.add("kalawant");   fail fast
		}
		
		Collections.sort(s);
		System.out.println(s);
	}

}
