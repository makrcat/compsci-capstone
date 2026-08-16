package core;

import java.nio.file.Paths;

import processing.core.PApplet;
import processing.core.PImage;

import java.io.File;

/*
 * 〈๑꒡ᆽ꒡๑
 */

/**
 * The GameImage class represents the images of various elements in the game
* @author Leshui Feng
* 
*/

public class GameImage {
	private PApplet surface;
	public String name;
	
	private PImage image;
	private String path;

    public GameImage(PApplet surface, String name) {
    	// everything setting up should be in here, probably to avoid the lag I guess
    	
    	this.surface = surface;
    	this.name = name;
      
    	this.path = getImagePath(name);
		this.image = surface.loadImage(path);
		
		System.out.println("Loaded image at: " + path);

    }	
 
    public PImage getImage() {
    	return image;
    }
    
    public static String getImagePath(String name) {
    	//String reut = System.getProperty("user.dir");
		//String path = Paths.get(reut, "img/" + name).toString();
		// System.out.println("Current working directory: " + System.getProperty("user.dir"))
		
    	//return path;
    	return "img/"+name;
    }
    
    public static String getImagePathOutsideImgFolder(String name) {
    	//String reut = System.getProperty("user.dir");
		//String path = Paths.get(reut, name).toString();
		// System.out.println("Current working directory: " + System.getProperty("user.dir"))
		return name;
    	//return path;
    }
    
    /**
     * draws the PImage 
     * @param x x coordinate of the image
     * @param y y coordinate of the image
     */
    public void draw(double x, double y) {
        	surface.image(image, (float) x, (float) y, (float)image.width, (float)image.height);
    }
    /**
     * draws the PImage 
     * @param x x coordinate of the image
     * @param y y coordinate of the image
     * @param width the width of the image
     * @param height the height of the image
     */
    public void draw(double x, double y, double width, double height) {
    	surface.image(image, (float) x, (float) y, (float)width, (float) height);
    }
}