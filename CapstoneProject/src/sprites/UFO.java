package sprites;

import java.awt.geom.Rectangle2D;

import processing.core.PApplet;

/**MovingBlock with a UFO image. It moves either horizontally or vertically. 
 * The player can stand on the top but the beam on the bottom will deal damage.
 * @author Leshui Feng
 * 
 */
public class UFO extends MovingBlock {
	
	Rectangle2D.Double damageHb = null;
	/**
	 * Constructs a new UFO object
	
	 * @param surface the PApplet drawing surface that is being used
	 * @param mapX the initial x-coordinate position of the UFO on the map
	 * @param mapY the initial y-coordinate position of the UFO on the map
	 * @param segments the number of segments the UFO is made of 
	 * @param height the height of the UFO
	 * @param direction the direction of movement (usually 0 for horizontal, 1 for vertical)
	 * @param speed the movement speed of the UFO
	 * @param range the distance range within which the UFO moves back and forth
	 */
	public UFO(PApplet surface,  double mapX, double mapY, int segments, double height,
			int direction, double speed, double range) {

		super(surface, "UFO.png", mapX, mapY, segments, height, direction, speed, range);
	}
	
	public Rectangle2D.Double getDamageHitbox() {
		return damageHb;
	}
	 
	// this should update both hitboxes every time act is called
	@Override
	protected void updateHitbox() {
		getHitbox().setRect(getX(), getY() + 4, getWidth(), getHeight()- 70);
		
		if (damageHb == null) {
			damageHb = new Rectangle2D.Double(getX(), getY() + 30, getWidth(), getHeight() - 30);
			
		} else {
			damageHb.setRect(getX(), getY() + 30, getWidth(), getHeight() - 30);
		}
		
		
		// System.out.println("Hitbox IS updated");
	}
	
	
}
