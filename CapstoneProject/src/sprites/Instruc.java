package sprites;

import java.util.ArrayList;

import processing.core.PApplet;

/**
 *  A block with an image of a bottle. When the player touches the bottle, instructions appear
 * @author Leshui Feng
 *
 */
public class Instruc extends Block {

	public Instruc(PApplet surface, double mapX, double mapY, int segments, double height) {
		super(surface, "letter.png", mapX, mapY, segments, height);
	}
	
	@Override
	protected void updateHitbox() {

		getHitbox().setRect(getX(), getY(), getWidth(), getHeight());
	}
	
	
	/**
	 * shows the instructions
	 * @param surface
	 */
	public void special(PApplet surface) {

        surface.textSize(16);       
        surface.fill(255, 255, 255); 

        float textX = (float) this.getX();         
        float textY = (float) (this.getY() - 20);  


        surface.text("u know what to do", textX, textY);
        System.out.println("Trigger");
    }
}
