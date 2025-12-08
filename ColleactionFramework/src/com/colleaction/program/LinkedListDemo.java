package com.colleaction.program;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {
	public static void main(String[] args) {
		LinkedList<String> l=new LinkedList<String>();
		
		l.add("shahid");
		l.add("samir");
		l.add("kalawant");
		l.add("rohit");
		
		l.add("shahid");
		l.add(null);
		l.add(6, "sister");
		l.remove(5);
		
		
		
		System.out.println(l);
		
		Iterator<String> i=l.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
//			l.add("kolhapur");  fail fast		
		}
		
		
		System.out.println("------------------");
		
		Iterator<String> i1=l.descendingIterator();
		while(i1.hasNext())
			System.out.println(i1.next());
		
		//change the value 
		l.set(0, "ichalkaranji");
		System.out.println(l);
		
		
		//access the elements in index position
		System.out.println(l.get(1));
		
	}

}
