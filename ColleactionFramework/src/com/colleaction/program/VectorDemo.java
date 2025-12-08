package com.colleaction.program;

import java.util.Iterator;
import java.util.Vector;

public class VectorDemo {
	public static void main(String[] args) {
		Vector<String> v=new Vector<String>();
		
		v.add("java");
		v.add("python");
		v.add("sql");
		v.add("php");
		
		v.add("java");//doublicate value are allowed
		v.add(null);// null value are allowed
		
		System.out.println(v);
		
		Iterator<String> i=v.iterator();
		while(i.hasNext())
		{
			System.out.println(i.next());
//			v.add("advance php"); fail fast
		}
		v.addFirst("shahid");
		v.addLast("kalwant");
		System.out.println(v);
	}

}
