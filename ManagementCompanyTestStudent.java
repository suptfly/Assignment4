/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This management company Junit test class is for testing my management company java file
 * Due: 10/27/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ManagementCompanyTestStudent {

	@Test
	void testNoArgConstructor() { //testing no arg constructor
		//This code below tests the no arg constructor, making sure default values for all fields are set properly and that the properties array is initialized but its elements are null
		ManagementCompany company = new ManagementCompany();
		
		assertEquals("", company.getName());
		assertEquals("", company.getTaxID());
		assertEquals(0, company.getPropertiesCount());
		assertEquals(0.0, company.getMgmFeePer());
		
		assertEquals(0, company.getPlot().getX());
		assertEquals(0, company.getPlot().getY());
		assertEquals(10, company.getPlot().getWidth());
		assertEquals(10, company.getPlot().getDepth());
		
		assertNotEquals(null, company.getProperties());
		
		for (int i = 0; i < 5; i++) {
			assertEquals(null, company.getProperties()[i]);
		}
	}
	
	@Test
	void testThreeArgConstructor() { //testing three arg constructor
		//this method tests the 3 arg constructor and makes sure name, tax id and mgm fee are properly set but the default values as in the previous method are also set
		//this method also checks the properties array and plot for appropriate values
		ManagementCompany company = new ManagementCompany("Izzat", "55", 20);
		
		assertEquals("Izzat", company.getName());
		assertEquals("55", company.getTaxID());
		assertEquals(20.0, company.getMgmFeePer());
		assertEquals(0, company.getPropertiesCount());
		
		assertEquals(0, company.getPlot().getX());
		assertEquals(0, company.getPlot().getY());
		assertEquals(10, company.getPlot().getWidth());
		assertEquals(10, company.getPlot().getDepth());
		
		assertNotEquals(null, company.getProperties());
		
		for (int i = 0; i < 5; i++) {
			assertEquals(null, company.getProperties()[i]);
		}
	}
	
	@Test
	void testSevenArgConstructor() { //testing seven arg constructor
		//this method is like the methods above, however, now it checks if the management company plot has also been initialized to these proper values
		ManagementCompany company = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		
		assertEquals("Izzat", company.getName());
		assertEquals("55", company.getTaxID());
		assertEquals(20, company.getMgmFeePer());
		assertEquals(0, company.getPropertiesCount());
		
		assertEquals(0, company.getPlot().getX());
		assertEquals(1, company.getPlot().getY());
		assertEquals(6, company.getPlot().getWidth());
		assertEquals(3, company.getPlot().getDepth());
		
		assertNotEquals(null, company.getProperties());
		
		for (int i = 0; i < 5; i++) {
			assertEquals(null, company.getProperties()[i]);
		}
	}
	
	@Test
	void testCopyConstructor() { //testing copy constructor
		//this method tests if one ManagementCompany object was successfully copied to another
		//
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		ManagementCompany company2 = new ManagementCompany(company1);
		
		//checking if company 2 got company one's values
		assertEquals("Izzat", company2.getName());
		assertEquals("55", company2.getTaxID());
		assertEquals(20, company2.getMgmFeePer());
		assertEquals(0, company2.getPropertiesCount());
		
		assertEquals(0, company2.getPlot().getX());
		assertEquals(1, company2.getPlot().getY());
		assertEquals(6, company2.getPlot().getWidth());
		assertEquals(3, company2.getPlot().getDepth());
		
		assertNotEquals(null, company2.getProperties());
		
		for (int i = 0; i < 5; i++) {
			assertEquals(null, company2.getProperties()[i]);
		}
		
		//testing with different data now
		company1 = new ManagementCompany("Izzat", "55", 20);
		company2 = new ManagementCompany(company1);
		
		assertEquals("Izzat", company2.getName());
		assertEquals("55", company2.getTaxID());
		assertEquals(20, company2.getMgmFeePer());
		assertEquals(0, company2.getPropertiesCount());
		
		assertEquals(0, company2.getPlot().getX());
		assertEquals(0, company2.getPlot().getY());
		assertEquals(10, company2.getPlot().getWidth());
		assertEquals(10, company2.getPlot().getDepth());
		
		assertNotEquals(null, company2.getProperties());
		
		for (int i = 0; i < 5; i++) {
			assertEquals(null, company2.getProperties()[i]);
		}	
	}
	
	@Test
	void testFourArgAddProperty() { //testing 4 argument add property overloaded method
		//this method is for testing the overloaded add property method
		//here I am testing for null values, if the array of properties is full, if anything overlaps, or if management company doesn't encompass the plot
		ManagementCompany company = new ManagementCompany("hey","hi", 0);
		assertEquals(-2, company.addProperty(null, null, 0, null));
		
		company.addProperty("Jack", "MD", 20, "hey", 9, 9, 1, 1);
		company.addProperty("Vanessa", "Virginia", 35, "her", 4, 4, 1, 1);
		company.addProperty("Georgia", "", 35, "her", 6, 6, 1, 1);
		company.addProperty("Vanessa", "Virginia", 35, "her");
		company.addProperty("Vanessa", "Virginia", 35, "her", 8, 8, 1, 1);
		
		assertEquals(-1, company.addProperty("hey","hi",0, "hola"));
		
		company.removeLastProperty();
		assertEquals(-4, company.addProperty("hey","j", 0, "h"));
		
		company.removeLastProperty();
		assertEquals(3, company.addProperty("hey","j",0,"h"));
		assertEquals(4, company.getPropertiesCount());
	}
	
	@Test
	void testEightArgAddProperty() { //testing 8 argument overloaded add property method
		//this method tests the overloaded add property method
		//it is pretty much the same as the four argument overloaded method, except we test with 8 arguments now
		ManagementCompany company = new ManagementCompany("Izzat","MD",5, 0, 0, 8, 8);
		assertEquals(-2, company.addProperty(null, "MD", 0, "me", 0, 0, 1, 1));
		
		assertEquals(-3, company.addProperty("Jack", "MD", 20, "hey", 9, 9, 1, 1));
		company.addProperty("Vanessa", "Virginia", 35, "her", 4, 4, 1, 1);
		company.addProperty("Georgia", "", 35, "her", 6, 6, 1, 1);
		company.addProperty("Vanessa", "Virginia", 35, "her");
		company.addProperty("Vanessa", "Virginia", 35, "her", 7, 7, 1, 1);
		company.addProperty("Chris", "DE", 20, "him", 2, 2, 2, 2);
		
		assertEquals(-1, company.addProperty("hey","hi",0, "hola"));
		
		company.removeLastProperty();
		assertEquals(-4, company.addProperty("hey","j", 0, "h", 0, 0, 2, 2));
		
		company.removeLastProperty();
		assertEquals(3, company.addProperty("hey","j",0,"h", 7, 7, 1, 0));
		assertEquals(4, company.getPropertiesCount());
	}
	
	@Test 
	void testCopyAddProperty () { //testing the copy version of add property overloaded method
		//this method tests the overloaded add property method
		//here the only difference is we directly pass in a property object to test
		ManagementCompany company = new ManagementCompany("Izzat","MD",5, 0, 0, 8, 8);
		
		Property property1 = new Property("Alex", "NY", 60, "Me");
		assertEquals(0, company.addProperty(property1));
		
		Property property2 = new Property("Gabe", "NY", 10, "him");
		assertEquals(-4, company.addProperty(property2));
		
		assertEquals(-2, company.addProperty(null));
		
		Property property3 = new Property("Isaac", "NY", 20, "JIM", 7, 7, 2, 2);
		assertEquals(-3, company.addProperty(property3));
	}
	
	@Test
	void testRemoveLastProperty() { //this method tests removing the last property method
		//in this code, I test what happens when removing a property from the array and check appropriately
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me");
		company1.addProperty("Jack", "MD", 20, "hey", 1, 1, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 2, 2, 1, 1);
		
		assertEquals(3, company1.getPropertiesCount());
		
		assertNotEquals(null, company1.getProperties()[0]);
		assertNotEquals(null, company1.getProperties()[1]);
		assertNotEquals(null, company1.getProperties()[2]);
		assertEquals(null, company1.getProperties()[3]);
		assertEquals(null, company1.getProperties()[4]);
		
		company1.removeLastProperty();
		
		assertNotEquals(null, company1.getProperties()[0]);
		assertNotEquals(null, company1.getProperties()[1]);
		assertEquals(null, company1.getProperties()[2]);
		assertEquals(null, company1.getProperties()[3]);
		assertEquals(null, company1.getProperties()[4]);
		
		assertEquals(2, company1.getPropertiesCount());
		
		company1.removeLastProperty();
		
		assertNotEquals(null, company1.getProperties()[0]);
		assertEquals(null, company1.getProperties()[1]);
		assertEquals(null, company1.getProperties()[2]);
		assertEquals(null, company1.getProperties()[3]);
		assertEquals(null, company1.getProperties()[4]);
		
		assertEquals(1, company1.getPropertiesCount());
	}
	
	@Test
	void testIsPropertiesFull() { //testing if the properties array is full
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me", 0, 0, 1, 1);
		company1.addProperty("Jack", "MD", 20, "hey", 2, 2, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 4, 4, 1, 1);
		company1.addProperty("Georgia", "", 35, "her", 6, 6, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 8, 8, 1, 1);
		assertTrue(company1.isPropertiesFull()); //we added the 5 properties (max allowed)
		
		company1.removeLastProperty();
		assertFalse(company1.isPropertiesFull());
	}
	
	@Test
	void testGetPropertiesCount() { 
		//this method tests if the number of properties variable is correctly updated and its function for getting it is working properly
		//here we update the variable and test its function 
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me", 0, 0, 1, 1);
		company1.addProperty("Jack", "MD", 20, "hey", 2, 2, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 4, 4, 1, 1);
		company1.addProperty("Georgia", "", 35, "her", 6, 6, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 8, 8, 1, 1);
		assertEquals(5, company1.getPropertiesCount());
		
		company1.removeLastProperty();
		company1.removeLastProperty();
		assertEquals(3, company1.getPropertiesCount());
	}
	
	@Test
	void testGetTotalRent() { //method for testing if total rent method is working properly
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me", 1, 1, 1, 1);
		assertEquals(100, company1.getTotalRent());
		
		company1.addProperty("Jack", "MD", 20, "hey", 3, 3, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 6, 6, 2, 2);
		assertEquals(155, company1.getTotalRent());
		
		company1.removeLastProperty();
		assertEquals(120, company1.getTotalRent());
		
		company1.removeLastProperty();
		assertEquals(100, company1.getTotalRent());
		
		company1.removeLastProperty();
		assertEquals(0, company1.getTotalRent());
	}
	
	@Test 
	void testGetHighestRentProperty() { //method for testing if this get highest rent property method is returning the property object with the highest rent
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me", 2, 2, 1, 1);
		company1.addProperty("Jack", "MD", 20, "hey", 4, 4, 1, 1);
		company1.addProperty("Vanessa", "Virginia", 35, "her", 7, 7, 1, 1);
		assertEquals(100, company1.getHighestRentProperty().getRentAmount());
		
		company1.addProperty("Jones", "NY", 101, "you", 0, 0, 1, 1);
		assertEquals(101, company1.getHighestRentProperty().getRentAmount());
	}
	
	@Test
	void testIsManagementFeeValid() { //testing if mgm fee is valid
		ManagementCompany company = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		assertEquals(true, company.isManagementFeeValid());
		
		company = new ManagementCompany("Izzat", "55", -1, 0, 1, 6, 3);
		assertEquals(false, company.isManagementFeeValid());
	}
	
	@Test
	void testGetName() { 
		ManagementCompany company = new ManagementCompany("izzat", "55", 20, 0, 1, 6, 3);
		assertEquals("izzat", company.getName());
	}
	
	@Test 
	void testGetTaxID() {
		ManagementCompany company = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		assertEquals("55", company.getTaxID());
	}
	
	@Test
	void testGetProperties() {//testing the method that returns the array of type Property
		//here I am checking the property elements individually
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20);
		company1.addProperty("Alex", "md", 100, "me");
		company1.addProperty("Jack", "MD", 20, "hey", 1,1,9,9);
		
		ManagementCompany company2 = new ManagementCompany("Hey", "50", 20); 
		company2.addProperty(company1.getProperties()[0]);
		company2.addProperty(company1.getProperties()[1]);
		company2.addProperty(company1.getProperties()[2]);
		company2.addProperty(company1.getProperties()[3]);
		company2.addProperty(company1.getProperties()[4]);
		
		assertEquals("Alex", company2.getProperties()[0].getPropertyName());
		assertEquals("md", company2.getProperties()[0].getCity());
		assertEquals(100, company2.getProperties()[0].getRentAmount());
		assertEquals("me", company2.getProperties()[0].getOwner());
		
		assertEquals("Jack", company2.getProperties()[1].getPropertyName());
		assertEquals("MD", company2.getProperties()[1].getCity());
		assertEquals(20, company2.getProperties()[1].getRentAmount());
		assertEquals("hey", company2.getProperties()[1].getOwner());
		
		
		assertEquals(null, company2.getProperties()[2]);
		assertEquals(null, company2.getProperties()[3]);
		assertEquals(null, company2.getProperties()[4]);
	}
	
	@Test
	void testGetMgmFeePer() {
		ManagementCompany company = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		assertEquals(20, company.getMgmFeePer());
	}
	
	@Test
	void testGetPlot() { //testing if the correct plot is returned
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 20, 0, 1, 6, 3);
		Plot plot = new Plot(company1.getPlot());
		
		assertEquals(0, plot.getX());
		assertEquals(1, plot.getY());
		assertEquals(6, plot.getWidth());
		assertEquals(3, plot.getDepth());
	}
	
	@Test 
	void testToString() { //testing the toString method
		ManagementCompany company1 = new ManagementCompany("Izzat", "55", 30, 0, 0, 5, 5);
		company1.addProperty("Alex", "md", 100, "me", 0, 0, 1, 1);
		company1.addProperty("Jack", "MD", 20, "hey", 4, 4, 1, 1);
		
		String state = "";
		state += "List of the properties for " + "Izzat" + ", taxID: " + "55" + "\n";
		state += "______________________________________________________\n";
		
		state += "Alex" + "," + "md" + "," + "me" + "," + 100.0 + "\n";
		state += "Jack" + "," + "MD" + "," + "hey" + "," + 20.0 + "\n";
		state += "______________________________________________________\n\n";
		state += " total management Fee: " + 120 * (30 / 100.0);
		
		assertEquals(state, company1.toString());
	}
}