package sprites;

import java.awt.Image;
import java.awt.Rectangle;

import processing.core.PApplet;
import processing.core.PImage;

import java.awt.geom.Point2D;

/*
 * 〈๑꒡ᆽ꒡๑〉
 *  
 *  Changelog:
 *  - Sierra/Sunnie: create Block.java
 *  - Leshui: hierarchy and many changes with how block is generated
 */

// A block is something that the player can stand on top of. 
// Something happens when the block is in the way (the player cannot move downwards more)

// a BLOCK has its own width/height that are not put into the super.

import java.awt.geom.Rectangle2D;

import core.GameImage;

/**
 * A sprite with a image that the player can interact with
 * @author Leshui Feng
 * @author Sierra Ni
 * 
 */
public class Block extends Sprite {

	private boolean oneSegmentOnly = false;

	protected String type;
	protected int segments;

	private PImage[] images = new PImage[4];
	private double[] iw = new double[4];
	/**
	 * Constructs a Block object
	 *
	 * @param surface the PApplet surface used
	 * @param type the type of block 
	 * @param x the x-coordinate of the block
	 * @param y the y-coordinate of the block
	 * @param segments the number of segments in the block 
	 * @param height the height of the block
	 */
	public Block(PApplet surface, String type, double x, double y, int segments, double height) {
		super(surface, x, y, 0, height);
		// set it to 0 for
		// now, so java doesn't scream at me.
		this.segments = segments;
		this.type = type;

		setupImagesDimensions(surface, type, segments);
		
		
	}
	

	@Override
	protected void updateHitbox() {
		int outer = 4;

		getHitbox().setRect(getX() + outer, getY() + outer, getWidth() - outer * 2, getHeight() - outer * 2);
	}
	
	public String getType() {
		return type;
	}
	
	
	/**
	 * Loads the appropriate images for each type of object and calculates their scaled widths.
	 * If the object has multi-segment objects like sponges, it computes the total width based on individual segments
	 *
	 *
	 * @param surface the PApplet surface used for loading images
	 * @param type the type of object
	 * @param segments the number of segments used for multi-part objects
	 */
	private void setupImagesDimensions(PApplet surface, String type, int segments) {
		// you must set the width

		if (type.equals("sponge")) {
			this.shouldDrawHb = false;
			images[0] = surface.loadImage(GameImage.getImagePath("sponge_start.png"));
			images[1] = surface.loadImage(GameImage.getImagePath("sq1.png"));
			images[2] = surface.loadImage(GameImage.getImagePath("sq2.png"));
			images[3] = surface.loadImage(GameImage.getImagePath("sponge_end.png"));
			// images[4] = surface.loadImage(GameImage.getImagePath("octopus.png"));

			for (int i = 0; i < iw.length; i++) {
				iw[i] = images[i].width * (getHeight() / images[i].height); // scaling
			}

			setWidth(iw[0] + iw[1] + (segments - 1) * iw[2] + iw[3]); // now width is set! hooray!

			return;

		} else {

			oneSegmentOnly = true;

			if (type.equals("jelly")) {
				
				images[0] = surface.loadImage(GameImage.getImagePath("another.png"));

			} else if (type.equals("jelly-comb")) {
				
				images[0] = surface.loadImage(GameImage.getImagePath("comb.png"));

			} else if (type.equals("jelly-green")) {
				
				images[0] = surface.loadImage(GameImage.getImagePath("green.png"));

			} else if (type.equals("jelly-pink")) {
				
				images[0] = surface.loadImage(GameImage.getImagePath("c.png"));

			} else if (type.equals("bubble")) {

				images[0] = surface.loadImage(GameImage.getImagePath("bubble.png"));

			} else if (type.equals("crate")) {

				images[0] = surface.loadImage(GameImage.getImagePath("box.png"));

			} else if (type.equals("fish")) {

				images[0] = surface.loadImage(GameImage.getImagePath("fis.png"));

			} else if (type.equals("octopus")) {

				images[0] = surface.loadImage(GameImage.getImagePath("octopus.png"));
				
			} else if (type.equals("castle")) {

				images[0] = surface.loadImage(GameImage.getImagePath("castle.png"));
				
			} else if (type.equals("spawner")) {
				
				images[0] = surface.loadImage(GameImage.getImagePath("spawner.png"));
				
			} else {
				images[0] = surface.loadImage(GameImage.getImagePath(type));
			}

			iw[0] = images[0].width * (getHeight() / images[0].height);

			setWidth(iw[0]);
			return;
		}

	}

	public void draw() {

		float x = (float) getX();
		float y = (float) getY();

		if (!oneSegmentOnly) {

			SURFACE.image(images[0], x, y, (float) iw[0], (float) getHeight());
			x += iw[0];

			if (segments > 0) {
				SURFACE.image(images[1], x, y, (float) iw[1], (float) getHeight());
				x += iw[1];
			}

			for (int i = 0; i < segments - 1; i++) {
				SURFACE.image(images[2], x, y, (float) iw[2], (float) getHeight());

				x += iw[2];
			}

			SURFACE.image(images[3], x, y, (float) iw[3], (float) getHeight());

		} else {

			SURFACE.image(images[0], x, y, (float) iw[0], (float) getHeight());

		}

		drawHitbox();
		
		/*

		if (this instanceof MovingBlock) {
			MovingBlock augh = (MovingBlock) this;
			augh.drawAllowed(SURFACE);
		}
		
		*/
	}
	
	
	
	protected void changeLoadedImage(PImage p) {
		images[0] = p;
	}
	


}
