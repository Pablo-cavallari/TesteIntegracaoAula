package br.com.unicuritiba.superheroapp.models;

public class Superhero {
	
	private String name;
	private String fullName;
	private String image;
	
	
	
	public Superhero(String name, String fullName, String image) {
		super();
		this.name = name;
		this.fullName = fullName;
		this.image = image;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	
	@Override
	public String toString() {
		return getName() + " - " + getFullName() + " - " + getImage();
	}
	
	

}
