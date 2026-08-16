package sprites;


import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import processing.core.PApplet;

/**
 *  A block that moves. One type can move only horizontally or only vertically and 
 * one type can move horizontally and vertically

 * @author Leshui Feng
 * @author Sierra Ni
 * */
public class MovingBlock extends Block {

	private int direction;
	public boolean down = false;
	double currentOffset;

	protected double speed;
	protected double moveRange;
	protected double ogX, ogY;
	protected double deltaX, deltaY;



	private Rectangle2D.Double allottedMovementBox = null;

	private Rectangle2D.Double checkTopCollisionBox = new Rectangle2D.Double();

	 /**
     * Constructs a MovingBlock at the given position, with specified type, segments, height, direction, speed, and range.
     *
     * @param surface the PApplet surface used for loading images
     * @param type the type of block
     * @param mapX the x-coordinate of the block
     * @param mapY the y-coordinate of the block
     * @param segments the number of segments for multi-part blocks
     * @param height the height of the block
     * @param direction the movement direction: 0 for horizontal, 1 for vertical
     * @param speed the speed of the block's movement
     * @param range the total range the block can move within
     */
	public MovingBlock(PApplet surface, String type, double mapX, double mapY, int segments, double height,
			int direction, double speed, double range) {
		super(surface, type, mapX, mapY, segments, height);

		// System.out.println("I got a segments" + segments);

		this.direction = direction; // 0 means horizontal, 1 means vertical
		this.speed = speed;
		this.moveRange = range;
		this.ogX = mapX;
		this.ogY = mapY;

		// what

		this.allottedMovementBox = new Rectangle2D.Double();
		allottedMovementBox.setRect(getX() - ((range - getWidth()) / 2),

				getY() - ((range - getHeight()) / 2), range, range);

	}
	
	public MovingBlock(PApplet surface, String type, double mapX, double mapY, int segments, double height,
			int direction, double speed, double rangex, double rangey) {
		super(surface, type, mapX, mapY, segments, height);

		

		this.direction = direction; // 0 means horizontal, 1 means vertical
		this.speed = speed;
		this.moveRange = -1;
		this.ogX = mapX;
		this.ogY = mapY;

	}

	public double getSpeed() {
		return speed;
	}

	public String getType() {
		return type;
	}

	/**
	 * makes the block move by updating the position
	 */
	public void act(ArrayList<Sprite> sprites) {
	
		if (direction == 0) {
			setY(getY() + speed);
			deltaY = speed;

			if (Math.abs(getY() - ogY) >= moveRange) {
				speed *= -1;
			}
		} else {
			setX(getX() + speed);
			deltaX = speed;

			if (Math.abs(getX() - ogX) >= moveRange) {
				speed *= -1;
			}
		}
		
		updateHitbox();
		updateTopCollisionBox();
		

	}

	public Rectangle2D.Double getTopCollisionBox() {
		return checkTopCollisionBox;
	}
	/**
	 * Updates the top collision box by setting it just above the current hitbox. 
	 * This box is used to detect collisions from the top side of the block.
	 */
	private void updateTopCollisionBox() {
		Rectangle2D hb = getHitbox();

		checkTopCollisionBox.setRect(

				hb.getX(), hb.getY() - 1, hb.getWidth(), hb.getHeight());
	}

	/**
	 * 
	 * @return rate that the block moves horizontally
	 */
	public double getDeltaX() {
		return deltaX;

	}
	/**
	 * 
	 * @return rate that the block moves vertically
	 */
	public double getDeltaY() {
		return deltaY;
	}

	/**
	 * 
	 * @param surface 
	 */
	public void drawAllowed(PApplet surface) {
		if (allottedMovementBox != null) {
			surface.noFill();
			surface.stroke(0, 255, 0);
			surface.strokeWeight(1);
			surface.rect((float) allottedMovementBox.getX(), (float) allottedMovementBox.getY(),
					(float) allottedMovementBox.getWidth(), (float) allottedMovementBox.getHeight());
		}

	}
	
	protected void setDeltaX(double x) {
		deltaX = x;
	}
	
	protected void setDeltaY(double y) {
		deltaY = y;
	}

}
