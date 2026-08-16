package sprites;

import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Double;

import core.DrawingSurface;
import processing.core.PApplet;
import processing.core.PImage;

/*
 * 〈๑꒡ᆽ꒡๑〉
 *  
 *  Changelog:
 *  - Sierra/Sunnie: create Checkpoint.java
 */

/**
 * Block at the very bottom of the level that the player respawns to
 * @author Leshui Feng
 * @author Sierra Ni
 * 
 * 
 * 
 */
public class Checkpoint extends Sprite {

	private PImage img;
	/**
	 * Constructs a Checkpoint object at the specified position and size with the given image.
	 *
	 * @param surface the PApplet surface used
	 * @param img the image to display for the checkpoint
	 * @param mapX the x-coordinate of the checkpoint
	 * @param mapY the y-coordinate of the checkpoint
	 * @param width the width of the checkpoint
	 * @param height the height of the checkpoint
	 */
	public Checkpoint(PApplet surface, PImage img, double mapX, double mapY, double width, double height) {
		super(surface, mapX, mapY, width, height);
		this.img = img;
	}

	public double getXLocation() {
		return getX();
	}

	public double getYLocation() {
		return getY();
	}

	public void draw() {
		SURFACE.image(img, (float) getX(), (float) getY(), (float) getWidth(), (float) getHeight());
		drawHitbox();
	}

}
