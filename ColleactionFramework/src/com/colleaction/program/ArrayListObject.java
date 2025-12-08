package com.colleaction.program;
import java.util.*;

public class ArrayListObject {
	public static void main(String[] args) {
		Film f=new Film("the matrix", 2000, "action", "english", 9.0);
		Film f1=new Film("pk", 2008, "action", "hindi", 10);
		Film f2=new Film("sholay", 2017, "action", "marathi", 10);
		
		ArrayList<Film> films=new ArrayList<>();
		films.add(f);
		films.add(f1);
		films.add(f2);
		
//		System.out.println(films);
		System.out.println("ArrayList size:-"+films.size());
		
		for(int i=0;i<films.size();i++)
		{
			System.out.println(films.get(i));
		}
		
		
//		only name can access getName used methode
//		for(int i=0;i<=2;i++)
//		{
//			System.out.println(films.get(i).getName());
//		}
		
	}

}
