package com.colleaction.program;

//import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class FailSafeArrayList {
	public static void main(String[] args) {
		CopyOnWriteArrayList<String> a=new CopyOnWriteArrayList<>();
		
		a.add("a");
		a.add("b");
		a.add("c");
		a.add("d");
		
		Iterator<String> i=a.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
			
			
			a.add("shahid");
		}
		System.out.println(a);
	}

}
