package sprites;

import processing.core.PApplet;

/**
 * Block with an image of a castle
 * @author Sunnie Gao
 * 
 */
public class Castle extends Block {

    /**
     * Constructs a Castle block at the specified position with the given dimensions.
     *
     * @param surface the PApplet surface that is used
     * @param mapX the x-coordinate of the castle
     * @param mapY the y-coordinate of the castle
     * @param segments the number of segments (typically 1 for the castle)
     * @param height the height of the castle
     */
	public Castle(PApplet surface, double mapX, double mapY, int segments, double height) {
		super(surface, "castle.png", mapX, mapY, segments, height);
	}
	
}
