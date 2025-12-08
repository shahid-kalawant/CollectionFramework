package com.colleaction.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListMoreFunction {
	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<>();
		a.add("virat");
		a.add("dhoni");
		a.add("sachin");
		a.add("siraj");
		a.add("pat cummins");
		
		/* frist method
		for(int i=0;i<=4;i++)
		{
			System.out.println(a.get(i));
			
		}
		
		*/
		
		
		/* second method
		Iterator<String> t=a.iterator();
		{
			while(t.hasNext())
				System.out.println(t.next());
		}
		*/
		
		
		//insert the elements
		a.add(2,"sahmi");
		a.add(4,"irfan pathan");
		
		//thrid method
		for(String s:a)
		{
			System.out.println(s);
		}
		
		System.out.println("--------------------");
		
		
		//remove the elements
		a.remove("pat cummins");
		Iterator<String> w=a.iterator();
		while(w.hasNext())
		{
			System.out.println(w.next());
		}
		
		
		//check
		System.out.println(a.contains("sachin"));
		
		System.out.println("----------------");
		
		
		System.out.println(a.reversed());
		
		System.out.println("--------- --------------");
		
		Collections.sort(a);
		System.out.println(a);
		
		
		
		
		
		
	}

}
