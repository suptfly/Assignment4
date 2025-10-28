/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This PropertyTest Junit class tests the Property class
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

class PropertyTestStudent {

	@Test
	void testNoArgConstructor() { //testing no arg constructor
		Property property = new Property();
		
		assertEquals("", property.getCity()); //strings are initialized empty string and double is default 0
		assertEquals("", property.getOwner());
		assertEquals("", property.getPropertyName());
		assertEquals(0.0, property.getRentAmount());
		
		assertEquals(0, property.getPlot().getX()); //default plot
		assertEquals(0, property.getPlot().getY());
		assertEquals(1, property.getPlot().getWidth());
		assertEquals(1, property.getPlot().getDepth());
	}
	
	@Test
	void testFourArgConstructor() { //testing four arg constructor
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me"); 
		
		assertEquals("Izzat", property.getPropertyName()); //strings are initialized properly along with rent amount
		assertEquals("Gaithersburg", property.getCity());
		assertEquals("Me", property.getOwner());
		assertEquals(50, property.getRentAmount());
		
		assertEquals(0, property.getPlot().getX()); //default plot
		assertEquals(0, property.getPlot().getY());
		assertEquals(1, property.getPlot().getWidth());
		assertEquals(1, property.getPlot().getDepth());
	}
	
	@Test
	void testEightArgConstructor() { //testing 8 arg constructor
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me", 4, 3, 1, 2); 
		
		assertEquals("Izzat", property.getPropertyName()); //initialized
		assertEquals("Gaithersburg", property.getCity());
		assertEquals("Me", property.getOwner());
		assertEquals(50, property.getRentAmount());
		
		assertEquals(4, property.getPlot().getX()); //plot initialized accordingly
		assertEquals(3, property.getPlot().getY());
		assertEquals(1, property.getPlot().getWidth());
		assertEquals(2, property.getPlot().getDepth());	
	}
	
	@Test
	void testCopyConstructor() { //testing copy constructor
		Property property1 = new Property("Izzat", "Gaithersburg", 50, "Me", 4, 3, 1, 2);
		Property property2 = new Property(property1); //property one is copied
		
		assertEquals("Izzat", property2.getPropertyName()); //testing if property 2 got the copy of property one
		assertEquals("Gaithersburg", property2.getCity());
		assertEquals("Me", property2.getOwner());
		assertEquals(50, property2.getRentAmount());
		
		assertEquals(4, property2.getPlot().getX());
		assertEquals(3, property2.getPlot().getY());
		assertEquals(1, property2.getPlot().getWidth());
		assertEquals(2, property2.getPlot().getDepth());
	}
	
	@Test
	void testGetPlot() { //testing if the plot object within the property object was returned properly
		Property property = new Property("", "", 0, "", 1, 0, 2, 3); 
		Plot plot = property.getPlot();
		
		assertEquals(1, plot.getX());
		assertEquals(0, plot.getY());
		assertEquals(2, plot.getWidth());
		assertEquals(3, plot.getDepth());
	}
	
	@Test
	void testGetPropertyName() {
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me");
		
		assertEquals("Izzat", property.getPropertyName());
	}
	
	@Test 
	void testGetCity() {
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me");
		
		assertEquals("Gaithersburg", property.getCity());
	}
	
	@Test 
	void testGetOwner() {
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me");
		
		assertEquals("Me", property.getOwner());
	}
	
	@Test
	void testGetRentAmount() {
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me");
		
		assertEquals(50, property.getRentAmount());
	}
	
	@Test
	void testToString() {
		Property property = new Property("Izzat", "Gaithersburg", 50, "Me");
		
		assertEquals("Izzat,Gaithersburg,Me,50.0", property.toString());
	}
}