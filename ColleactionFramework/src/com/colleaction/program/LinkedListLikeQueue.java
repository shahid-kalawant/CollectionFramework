package com.colleaction.program;

import java.util.LinkedList;

public class LinkedListLikeQueue {
	public static void main(String[] args) {
		LinkedList<String> l=new LinkedList<String>();
		
		l.add("cricket");
		l.add("botbool");
		l.add("gaming");
		
		//fritst and second elements adding 
		l.addFirst("ff");
		l.addLast("bgmi");
		System.out.println(l);
		
		//frist and second elements remove
		l.removeFirst();
		l.removeLast();
		System.out.println(l);
		
		l.removeFirstOccurrence("cricket");
		System.out.println(l);
		
		
		
		
		
		
	}

}
