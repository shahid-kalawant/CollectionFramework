package com.colleaction.program;

public class Film {
	private String name;
	private int releasedate;
	private String gener;
	private String language;
	private double rating;
	
	
	

	public Film(String name, int releasedate, String gener, String language, double rating) {
		super();
		this.name = name;
		this.releasedate = releasedate;
		this.gener = gener;
		this.language = language;
		this.rating = rating;
	}




	@Override
	public String toString() {
		return "Film [name=" + name + ", releasedate=" + releasedate + ", gener=" + gener + ", language=" + language
				+ ", rating=" + rating + "]";
	}

	
//	only name can display
//	public String getName() {
//		return name;
//	}
	
	
	
	
	
	

}
