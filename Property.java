/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This Property class represents a property with rent, owner, city, and property name
 * Due: 10/27/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

public class Property { //Property class 
	//private fields representing the data of the Property object (it's city, rent, plot, etc)
	private String city, owner, propertyName;
	private Plot plot;
	private double rentAmount;
	
	public Property () { //no arg constructor
		city = ""; //setting all string fields to empty strings
		owner = "";
		propertyName = "";
		
		plot = new Plot(); //creating a default plot 
	}
	
	public Property (String propertyName, String city, double rentAmount, String owner) { //four arg constructor
		this.propertyName = propertyName; //initializing fields using the this reference variable
		this.city = city;
		this.owner = owner;
		this.rentAmount = rentAmount;
		
		plot = new Plot(); //creating a default plot 
	}
	
	public Property (String propertyName, String city, double rentAmount, String owner, int x, int y, int width, int depth) { //8 arg constructor
		this.propertyName = propertyName; //initializing fields using the this reference variable
		this.city = city;
		this.owner = owner;
		this.rentAmount = rentAmount;
		
		plot = new Plot(x, y, width, depth); //creating a plot using the Plot class's four arg constructor
	}
	
	public Property (Property otherProperty) { //copy constructor (copying otherProperty, not the reference)
		city = otherProperty.city; //setting all the fields of this current object equal to the ones of the object to make a copy of
		owner = otherProperty.owner;
		propertyName = otherProperty.propertyName;
		rentAmount = otherProperty.rentAmount;
		
		plot = new Plot(otherProperty.plot.getX(), otherProperty.plot.getY(), otherProperty.plot.getWidth(), otherProperty.plot.getDepth());
		//making a new plot based on the otherProperty object's plot values 
	}
	
	
	//THE JAVA DOC DOES NOT SPECIFY ANY SETTERS for this class (I don't know what to use as a setter or anything about them)
	//the assignment says to base your code off the javadoc
	//getters
	public Plot getPlot () { 
		//return a deep copy of this object's plot using the new operator and the Plot class's copy constructor
		return new Plot(plot);
	}
	
	public String getPropertyName () {
		return propertyName;
	}
	
	public String getCity () {
		return city;
	}
	
	public double getRentAmount () {
		return rentAmount;
	}
	
	public String getOwner() {
		return owner;
	}
	
	//toString method
	public String toString() {
		//no spaces, returns state of the property object 
		return propertyName + "," + city + "," + owner + "," + rentAmount;
	}
}