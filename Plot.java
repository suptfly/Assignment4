/*
 * Class: CMSC203 
 * Instructor: Huseyin Aygun
 * Description: This Plot class represents a plot with coordinates and size
 * Due: 10/27/2025
 * Platform/compiler: JDK version 21.0.7, Eclipse version 2025-03
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Izzat Ismailov
*/

public class Plot { //Plot class 
	//private fields representing size and coordinates of the plot object
	private int depth, width, x, y;
	
	public Plot () { //no arg-constructor 
		width = 1; //width and depth are 1 (default plot)
		depth = 1;
	}
	
	public Plot (int x, int y, int width, int depth) { //four arg constructor 
		this.width = width; //using this reference variable to initialize all the fields of this object based on parameters
		this.depth = depth;
		this.x = x;
		this.y = y;
	}
	
	public Plot (Plot otherPlot) { //copy constructor (copying the passed in plot (not the reference) to make a new one) 
		//this line below calls the four arg constructor with the passed in plot's fields to make a copy of the passed in plot
		this(otherPlot.x, otherPlot.y, otherPlot.width, otherPlot.depth);
	}
	
	public boolean overlaps (Plot plot) { //this method determines if the two plots overlap
		//the instructions are ambiguous, so I will be using this method with the thought in mind that if two edges simply touch, they are not overlapping
		if ((plot.x + plot.width) > x && plot.x < (x + width)) {
			if ((plot.y + plot.depth) > y && plot.y < (y + depth)) {
				return true; //plots overlap
			}
		}
			
		//the above if statements check if the x and y coordinates of the outside edge of the given plot are in the range (exclusive) of this current plot
		
		return false; //plots don't overlap 
	}
	
	public boolean encompasses (Plot plot) { //checks if the calling plot object fully contains the given one (parameter) (inclusive checking, edges allowed to touch)
		if (plot.width > width || plot.depth > depth || plot.y < y || plot.x < x || plot.y > y + depth || plot.x > x + width) {
			return false; //doesn't encompass
		}
		//for the above if statement obviously the plot's width and depth cannot be greater than this plot object's width/depth to be contained by it (inclusive of edges)
		//additionally, if the top left corner of the given plot is outside the top left corner of this plot object, then it cannot be contained by this plot object (even with inclusiveness)
		
		if ((plot.y + plot.depth) > (y + depth) || (plot.x + plot.width) > (x + width)) {
			//if either the given plot's bottom or right side is outside the range of this plot (we checked for the left side and top in the first if)
			return false; //doesn't encompass
		}
		
		return true; //this plot object encompasses the given one
	}	
	
	//setters
	public void setX (int x) {
		this.x = x;
	}
	
	public void setY (int y) {
		this.y = y;
	}
	
	public void setWidth (int width) {
		this.width = width;
	}
	
	public void setDepth (int depth) {
		this.depth = depth;
	}
	
	//getters
	public int getX () {
		return x;
	}
	
	public int getY () {
		return y;
	}
	
	public int getWidth () {
		return width;
	}
	
	public int getDepth () {
		return depth;
	}
	
	//to string method returning the state of this Plot object
	public String toString () {
		return "" + x + "," + y + "," + width + "," + depth; //no spaces after the commas
	}
}