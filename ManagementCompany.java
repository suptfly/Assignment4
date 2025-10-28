/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This management company class manages properties, rents, plot, etc.
 * Due: 10/27/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

public class ManagementCompany { //ManagementCompany class
	//public constant fields that belong to the ManagementCompany class
	public static final int MAX_PROPERTY = 5, MGMT_DEPTH = 10, MGMT_WIDTH = 10;
	
	//private fields representing the data of the management company object 
	private double mgmFeePer; 
	private String name, taxID;
	private int numberOfProperties;
	private Plot plot;
	private Property[] properties;
	
	public ManagementCompany () { //no arg constructor
		name = ""; //initializing name and taxID to empty strings 
		taxID = "";
		numberOfProperties = 0; //properties are 0 at the start 
		
		plot = new Plot(); //creating a default plot
		plot.setWidth(MGMT_WIDTH); //setting width and depth to max values 
		plot.setDepth(MGMT_DEPTH);
		
		
		properties = new Property[MAX_PROPERTY]; //initializing array of Property type with size MAX_PROPERTY
	}
	
	public ManagementCompany (String name, String taxID, double mgmFee) { //3 arg constructor
		this.name = name; //initializing fields
		this.taxID = taxID;
		mgmFeePer = mgmFee;
		numberOfProperties = 0;
		
		plot = new Plot(); //creating a default plot
		plot.setWidth(MGMT_WIDTH); //setting width and depth to max values 
		plot.setDepth(MGMT_DEPTH);
		
		properties = new Property[MAX_PROPERTY]; //initializing
	}
	
	public ManagementCompany (String name, String taxID, double mgmFee, int x, int y, int width, int depth) { //7 arg constructor
		this(name, taxID, mgmFee); //calling existing 3 arg constructor to initialize this.name, this.taxID, and this.mgmFeePer
		//although when calling this, it makes a new plot and properties array in the 3 arg constructor, when execution comes back here, it re-initializes them appropriately
		
		numberOfProperties = 0;
		
		plot = new Plot(x, y, width, depth); //creating new plot based on these parameters
		properties = new Property[MAX_PROPERTY]; //initializing array 
	}
	
	public ManagementCompany (ManagementCompany otherCompany) { //copy constructor (creating copy of otherCompany)
		//this line below copies all of the otherCompany fields to this object's fields using the existing 7arg constructor
		this(otherCompany.name, otherCompany.taxID, otherCompany.mgmFeePer, otherCompany.plot.getX(), otherCompany.plot.getY(), otherCompany.plot.getWidth(), otherCompany.plot.getDepth());
		
		//this line below sets the properties array equal to the deep copy properties array returned by otherCompany's getProperties method
		properties = otherCompany.getProperties();
		
		//this method sets numberOfProperties equal to the number of properties that otherCompany had 
		numberOfProperties = otherCompany.getPropertiesCount();
	}
	
	public int addProperty (String name, String city, double rent, String owner) { //overloaded method for adding properties	
		if (name == null || city == null || owner == null) { //if the property object is null
			//null meaning that the object's fields are null
			return -2; //return -2
		}
		
		//if the property object's fields passed in aren't null, then create a new property object with the given parameters
		Property newProperty = new Property(name, city, rent, owner);
		
		return addProperty(newProperty); //calling overloaded addProperty method to handle the rest of the code
		//returning whatever int value addProperty overloaded returned 
	}
	
	public int addProperty (String name, String city, double rent, String owner, int x, int y, int width, int depth) { //overloaded method for adding properties
		if (name == null || city == null || owner == null) { //if the property object is null
			//null meaning that the object's fields are null
			return -2; //return -2
		}
		
		//if the property object's fields passed in aren't null, then create a new property object with the given parameters
		Property newProperty = new Property(name, city, rent, owner, x, y, width, depth);
		
		return addProperty(newProperty); //calling overloaded addProperty method to handle the rest of the code
		//returning whatever int value addProperty overloaded returned 
	}
	
	public int addProperty(Property property) { //overloaded method for adding properties
		int addedIndex = 0; //if the property was added to the array of Property type, then this is the index where it was added
		
		if (isPropertiesFull()) { //if the array is full
			return -1; //return -1
		}
		
		if (property == null) { //if the property object has not been initialized/is null somehow
			return -2; //return -2
		}
		
		if (!plot.encompasses(property.getPlot())) { //if this plot object in management company doesn't encompass the parameter property's plot
			return -3; //return -3
		}
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through each property in properties array
			if (properties[i] != null && property.getPlot().overlaps(properties[i].getPlot())) {
				//if the current property object in the array is not null/exists
				//and if the parameter property's plot overlaps any property plot in the array 
				return -4; //return -4
			}
		} 
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //loop through each property in the array
			if (properties[i] == null) { //when there is an empty slot
				properties[i] = new Property(property); //assigning deep copy to properties[i] 
				addedIndex = i; //index where the new property was added
				numberOfProperties++; //number of properties has increased by one
				break; //break out 
			}
		}
		
		return addedIndex; //return the index where the property object was added to the array
	}

	public void removeLastProperty () { //method for removing the last property in the properties array
		for (int i = MAX_PROPERTY - 1; i >= 0; i--) { //starting with the last element in the properties array and going all the way to the first one
			if (properties[i] != null) { //if the properties object at ith index exists (this is the object furthest in the array)
				properties[i] = null; //nullify the object
				numberOfProperties--; //one less property
				break; //break out
			}
		}
	}
	
	public boolean isPropertiesFull () { //method for checking if the properties array is full (no null objects) 
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through array
			if (properties[i] == null) { //if there is even one properties object that is null/nothing there
				return false; //the array is not full
			}
		}
		
		return true; //if there were no null objects (array is full)
	}
	
	//getters
	public int getPropertiesCount () { //return number of properties
		return numberOfProperties;
	}
	
	public double getTotalRent () { //method for returning the total rent
		double totalRent = 0; //totalRent variable
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through array
			if (properties[i] != null) { //if the object exists at the ith index
				totalRent += properties[i].getRentAmount(); //increase totalRent by the rent of the property object
			}
		}
		
		return totalRent; //return total rent of all properties
	}
	
	public Property getHighestRentProperty () { //method for getting the highest rent of all property objects
		double highest = 0; //highest rent variable
		int finalHighestIndex = 0; //highest rent index (what index it was found at in the array)
		boolean nonNullFound = false; //a variable as a precaution if properties has only null objects
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through array
			if (properties[i] != null) { //if a property object exists there
				highest = properties[i].getRentAmount(); //highest is set to the first object's rent in the array that is not null
				finalHighestIndex = i; //highestIndex for now 
				nonNullFound = true; //at least one property object exists
				break; //break out
			}
		}
		
		if (!nonNullFound) { //if all elements in properties array are null (precaution)
			return null; //return null
		}

		//if highestIndex is the last element, then this loop won't even execute
		for (int i = finalHighestIndex + 1; i < MAX_PROPERTY; i++) { //looping through the remainder of the array
			if (properties[i] != null) { //if the current property object exists
				if (properties[i].getRentAmount() > highest) { //if the rent of this object is greater than the highest variable
					highest = properties[i].getRentAmount(); //highest equals this property object's rent
					finalHighestIndex = i; //highest index changes accordingly
				}
			}
		}
		
		return new Property(properties[finalHighestIndex]); //return deep copy of the property with the highest rent
	}
	
	//this method was in the javadoc to get the property's index with the highest rent (but not in the assignment description)
	//however, the assignment says to base your code off of the java doc and this is what I am doing
	private int getHighestRentPropertyIndex () {
		double highest = 0; //highest rent variable
		int finalHighestIndex = 0; //highest rent index (what index it was found at in the array)
		boolean nonNullFound = false; //a variable as a precaution if properties has only null objects
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through array
			if (properties[i] != null) { //if a property object exists there
				highest = properties[i].getRentAmount(); //highest is set to the first object's rent in the array that is not null
				finalHighestIndex = i; //highestIndex for now 
				nonNullFound = true; //at least one property object exists
				break; //break out
			}
		}
		
		if (!nonNullFound) { //if all elements in properties array are null (precaution)
			return -1; //return negative one (not a valid index)
		}

		//if highestIndex is the last element, then this loop won't even execute
		for (int i = finalHighestIndex + 1; i < MAX_PROPERTY; i++) { //looping through the remainder of the array
			if (properties[i] != null) { //if the current property object exists
				if (properties[i].getRentAmount() > highest) { //if the rent of this object is greater than the highest variable
					highest = properties[i].getRentAmount(); //highest equals this property object's rent
					finalHighestIndex = i; //highest index changes accordingly
				}
			}
		}
		
		return finalHighestIndex; //return highest index
		//private method so no testing in junit
	}
	
	public boolean isManagementFeeValid () { //method to determine if mgmFeePer is a valid number
		if (mgmFeePer >= 0 && mgmFeePer <= 100) { //inclusive check
			return true; //return true (valid)
		}
		
		else {
			return false; //return false (invalid)
		}
	}
	
	//THE JAVA DOC DOES NOT SPECIFY ANY SETTERS for this class (I don't know what to use as a setter or anything about them)
	//the assignment says to base your code off the javadoc
	//getters
	public String getName () { 
		return name;
	}
	
	public String getTaxID () {
		return taxID;
	}
	
	public Property[] getProperties () { //method to return the properties array 
		Property[] newProperties = new Property[MAX_PROPERTY]; //creating a new property array
		
		for (int i = 0; i < MAX_PROPERTY; i++) { //looping through the properties array
			if (properties[i] != null) { //if a property object exists
				newProperties[i] = new Property(properties[i]);	//deep copy and setting it to new properties[i]
			}
			
			else {
				newProperties[i] = null; //just set new properties object to null
			}
		}
		
		return newProperties; //this will return a deep copy of the properties array (deep copy of the array object itself and the elements/objects it contains)
	}
	
	public double getMgmFeePer () { 
		return mgmFeePer;
	}
	
	public Plot getPlot () {
		return new Plot(plot); //return a deep copy of the plot 
	}
	
	//to string method 
	public String toString () {
		String state = ""; //string representing the state of the ManagementCompany object 
		
		state += "List of the properties for " + name + ", taxID: " + taxID + "\n";
		state += "______________________________________________________\n";
		
		//looping through the properties array
		for (int i = 0; i < MAX_PROPERTY; i++) {
			if (properties[i] != null) { //if the property object exists
				state += properties[i].getPropertyName() + "," + properties[i].getCity() + "," + properties[i].getOwner() + "," + properties[i].getRentAmount() + "\n";
			}
		}

		state += "______________________________________________________\n\n";
		state += " total management Fee: " + getTotalRent() * (mgmFeePer / 100.0);
		//the formula above is for the management fee of the properties, which is the total rent times the mgmFeePer as a decimal
		
		return state; //return the state of the object 
	}
}