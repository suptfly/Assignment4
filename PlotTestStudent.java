/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This PlotTest Junit class tests the plot class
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

class PlotTestStudent {

	@Test
	void testNoArgConstructor() { //no arg constructor test
		Plot plot = new Plot(); 
		
		assertEquals(0, plot.getX()); //default plot values
		assertEquals(0, plot.getY());
		assertEquals(1, plot.getWidth());
		assertEquals(1, plot.getDepth());
	}
	
	@Test
	void testFourArgConstructor() { //four arg constructor test
		Plot plot = new Plot(5, 5, 1, 3); 
		
		assertEquals(5, plot.getX()); //plot values
		assertEquals(5, plot.getY());
		assertEquals(1, plot.getWidth());
		assertEquals(3, plot.getDepth());
	}
	
	@Test
	void testCopyConstructor() { //copy constructor test
		Plot plot1 = new Plot(5, 4, 1, 3);
		Plot plot2 = new Plot(plot1); //copying plot 1
		
		assertEquals(5, plot2.getX()); //copied plot values
		assertEquals(4, plot2.getY());
		assertEquals(1, plot2.getWidth());
		assertEquals(3, plot2.getDepth());
		
	}
	
	@Test
	void testOverlaps() { //testing the overlaps method
		Plot plot = new Plot();
		Plot plot2 = new Plot();
		
		assertTrue(plot.overlaps(plot2));
		assertTrue(plot2.overlaps(plot));
		
		plot = new Plot(2,3,1,2);
		plot2 = new Plot(2,3,0,0);
		
		assertFalse(plot.overlaps(plot2));
		
		plot2.setWidth(1);
		plot2.setDepth(1);
		assertTrue(plot.overlaps(plot2));
		
		plot.setX(4);
		plot.setWidth(5);
		plot2.setX(1);
		plot2.setY(3);
		plot2.setWidth(4);
		assertTrue(plot.overlaps(plot2));
	}
	
	@Test
	void testEncompasses() { //testing the encompass method (contains)
		Plot plot = new Plot();
		Plot plot2 = new Plot(0,0,10,10);
		
		assertTrue(plot2.encompasses(plot));
		assertFalse(plot.encompasses(plot2));
		
		plot.setWidth(10);
		plot.setDepth(10);
		
		assertTrue(plot2.encompasses(plot));
		
		plot.setX(1);
		assertFalse(plot2.encompasses(plot));
	}
	
	@Test
	void testSetX() {
		Plot plot = new Plot(); //default plot (x defaults to 0)
		
		plot.setX(4);
		assertEquals(4, plot.getX());
	}
	
	@Test
	void testSetY() {
		Plot plot = new Plot(); //default plot (y defaults to 0)
		
		plot.setY(3);
		assertEquals(3, plot.getY());
	}
	
	@Test
	void testSetWidth() {
		Plot plot = new Plot(); //default plot (width defaults to 1)
		
		plot.setWidth(2);
		assertEquals(2, plot.getWidth());
	}
	
	@Test
	void testSetDepth() {
		Plot plot = new Plot(); //default plot (depth defaults to 1)
		
		plot.setDepth(7);
		assertEquals(7, plot.getDepth());
	}
	
	@Test
	void testGetX() {
		Plot plot = new Plot(); //x defaults to 0
		
		assertEquals(0, plot.getX());
	}
	
	@Test
	void testGetY() {
		Plot plot = new Plot(); //y defaults to 0
		
		assertEquals(0, plot.getY());
	}
	
	@Test
	void testGetWidth() {
		Plot plot = new Plot(2,3,4,6); //width = 4 here
		
		assertEquals(4, plot.getWidth());
	}
	
	@Test
	void testGetDepth() {
		Plot plot = new Plot(2,3,4,6); //depth = 6 here
		
		assertEquals(6, plot.getDepth());
	}
	
	@Test
	void testToString() {
		Plot plot = new Plot(2,3,4,6); //x = 2, y = 3, width = 4, depth = 6;
		
		assertEquals("2,3,4,6", plot.toString());
	}
}
