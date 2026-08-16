package sprites;

import java.util.ArrayList;

/**Something with a treasure inside
 * @author Leshui Feng
 * 
 */

import processing.core.PApplet;

public class Chest extends Block {

	boolean extra = false;
	/**
	 * Constructs a Chest object at a location 
	 *
	 * @param surface the PApplet surface used
	 * @param mapX the x-coordinate of the chest
	 * @param mapY the y-coordinate of the chest
	 * @param segments the number of segments of the chest
	 * @param height the height of the chest
	 */
	public Chest(PApplet surface, double mapX, double mapY, int segments, double height) {
		super(surface, "tr.png", mapX, mapY, segments, height);
	}
	

	@Override
	protected void updateHitbox() {

		getHitbox().setRect(getX(), getY(), getWidth(), getHeight());
	}
	
	/**
	 * gives player item for octopus immunity
	 * @param surface
	 * @param player
	 */
	public void special(PApplet surface, Player player) {

        surface.textSize(16);       
        surface.fill(255, 255, 255); 

        float textX = (float) this.getX();         
        float textY = (float) (this.getY() - 20);  
        
        if (extra == false) {
        	player.changeHealth(1);

        	surface.text("One extra heart :)", textX, textY);
        	extra = true;
        	
        	
        	/*
        	 * so thisi s really stupid but the i've literally hard coded the character to do a thing 
        	 * when it goes over a certain spot and a message still doesn't appear
        	 */

        	
        	
        	//System.out.println("HOW IS THIS NOT PRINTING ANYTHING");
        }
    }
}
