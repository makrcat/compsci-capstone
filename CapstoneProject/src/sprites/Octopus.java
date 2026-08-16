package sprites;

import java.util.ArrayList;

import processing.core.PApplet;

/**
 * MovingBlock with an octopus image. It moves horizontally across the screen in 10 second intervals
 * @author Sierra Ni
 * 
 */

public class Octopus extends MovingBlock {
	
	
	/**
	 * Constructs an Octopus object that moves within a specified range at a location 
	 *
	 * @param surface the PApplet surface used
	 * @param mapX the initial x-coordinate of the octopus
	 * @param mapY the initial y-coordinate of the octopus
	 * @param segments the number of segments of the octopus block
	 * @param height the height of the octopus block
	 * @param direction the movement direction (0 = horizontal, 1 = vertical)
	 * @param speed the speed of movement
	 * @param range the movement range of the octopus
	 */
	public Octopus(PApplet surface, double mapX, double mapY, int segments, double height,
	              int direction, double speed, double range) {
		super(surface, "octopus", mapX, mapY, segments, height, direction, speed, range);
	}

	@Override
	
	/**
	 * Moves the octopus horizontally across the screen
	 */
	public void act(ArrayList<Sprite> sprites) {

				moveByAmount(getSpeed(), 0);


	}
}
