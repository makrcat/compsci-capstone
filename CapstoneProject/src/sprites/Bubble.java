package sprites;

import java.util.ArrayList;

import core.GameImage;
import processing.core.PApplet;
import processing.core.PImage;

/**
 * A MovingBlock with an image of a bubble that moves upwards
 * @author Leshui Feng
 * 
 */
public class Bubble extends MovingBlock {
	
	double ogX, ogY;
	int count = 0;
	public boolean delSelf = false, resetSelf = false;
	double saveW;
	double saveH;
	private PImage popped, normal, nothing;

	
	/**
	 * Constructs a Bubble object at the specified position with given segments and height.
	 * Loads the popped bubble image for later use.
	 *
	 * @param surface the PApplet surface for drawing
	 * @param mapX the x-coordinate of the bubble
	 * @param mapY the y-coordinate of the bubble
	 * @param segments the number of segments of the bubble
	 * @param height the height of the bubble
	 */
	public Bubble(PApplet surface, double mapX, double mapY, int segments, double height) {
		super(surface, "bubble", mapX, mapY, segments, height, 0, 0, 0);
		ogX = mapX;
		ogY = mapY;
		
		saveW = getWidth();
		saveH = getHeight();
		
		
		popped = surface.loadImage(GameImage.getImagePath("pop.png"));
		normal = surface.loadImage(GameImage.getImagePath("bubble.png"));
		nothing = surface.loadImage(GameImage.getImagePath("no_bubble.png"));
	}

	public void resetSelf() {
		resetSelf = true;
		
	}
	@Override
	/**
	 * Makes the bubble slowly move upwards and side to side
	 */
	public void act(ArrayList<Sprite> sprites) {
		
		
		
		if (resetSelf) {
			changeLoadedImage(normal);
			count = 0;
			
			resetSelf = false;
			deltaX = 0;
			deltaY = 0;
			
			setWidth(saveW);
			setHeight(saveH);
		}
		
		if (getY() < 3300) {
			
			if (count < 10) {
				count ++;
				changeLoadedImage(popped);
				
				deltaX = 0;
				deltaY = 0;
				
			} else if (count == 10) {
		
					changeLoadedImage(nothing);
				
					setWidth(0);
					setHeight(0);
					
			} 
			
		} else {
	
		
		
			
			
			double time = System.currentTimeMillis() / 1000.0;
			double amplitude = 10;     // side-to-side wiggle
			double frequency = 2;      // how fast
	
			double sineOffset = Math.sin(time * frequency) * amplitude;
			double speedY = -5;      // constant upward movement
	
			double nextX = getX() + sineOffset * 0.1;
			double nextY = getY() + speedY;
			
			deltaX = sineOffset * 0.1;
			deltaY = speedY;
	
			setX(nextX);
			setY(nextY);
		}
	}
}
