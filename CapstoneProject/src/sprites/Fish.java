package sprites;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import processing.core.PApplet;

/**
 * A MovingBlock with an image of a fish. It moves randomly inside of a set x and y range.
 * @author Leshui Feng
 * 
 */
public class Fish extends MovingBlock {
	private double velocityX = 0, velocityY = 0;
	private Rectangle2D.Double allottedMovementBox = null;
	/**
     * Constructs a Fish object with specified movement ranges at a location
     *      
     * @param surface the PApplet surface used
     * @param type the type of fish
     * @param mapX the initial x-coordinate of the fish
     * @param mapY the initial y-coordinate of the fish
     * @param segments the number of segments of the fish block
     * @param height the height of the fish block
     * @param direction the movement direction (0 = horizontal, 1 = vertical)
     * @param speed the speed of movement
     * @param rangex the horizontal movement range
     * @param rangey the vertical movement range
     */
	public Fish(PApplet surface, String type, double mapX, double mapY, int segments, double height, int direction,
			double speed, double rangex, double rangey) {

		super(surface, type, mapX, mapY, segments, height, direction, speed, rangex, rangey);

		this.allottedMovementBox = new Rectangle2D.Double();
		allottedMovementBox.setRect(getX() - ((rangex - getWidth()) / 2), getY() - ((rangey - getHeight()) / 2), rangex,
				rangey);
	}

	@Override
	/**
	 * Moves fish based on velocity and handles collisions with other sprites,
	 * applies nudging to avoid fish overlappling and slows down their velocity over time inside the fish's movement area
	 * 
	 * @param sprites List of all sprites for collision checking.
	 */
    public void act(ArrayList<Sprite> sprites) {
		double angle, magnitude;

		// FISH ignores act velocity


			if (velocityX == 0 && velocityY == 0) {
		
					angle = Math.toRadians(-135 + Math.random() * 270);
					magnitude = 1 + Math.random() * 2;
					velocityX = Math.cos(angle) * magnitude;
					velocityY = Math.sin(angle) * magnitude;
			}


			double nextX = getX() + velocityX;
			double nextY = getY() + velocityY;

			Rectangle2D.Double predictedHitbox = new Rectangle2D.Double(nextX, nextY, getWidth(), getHeight() // mario
																												// height
			);

			Rectangle2D.Double leavePlayerRoom = new Rectangle2D.Double(nextX, nextY - 60, getWidth(), getHeight() + 60 // mario
																														// height
			);

			boolean can = true;

			// removing this doesn't make the speed faster by a lot
			for (Sprite an : sprites) {
				if (an == this)
					continue;
				/*
				 * if (an instanceof MovingBlock || an instanceof MovingDangerElement) {
				 * 
				 * if (leavePlayerRoom.intersects(an.getHitbox())) { can = false;
				 * 
				 * } }
				 */

				if (an instanceof MovingBlock) {
					if (leavePlayerRoom.intersects(an.getHitbox())) {
						if (an instanceof Fish) {

							MovingBlock otherFish = (Fish) an;

							Rectangle2D.Double thisHitbox = this.getHitbox();
							Rectangle2D.Double otherHitbox = otherFish.getHitbox();

							if (thisHitbox.intersects(otherHitbox)) {
								double nudgeSpeed = 2; // go away bro

								if (thisHitbox.getCenterY() < otherHitbox.getCenterY()) {

									this.velocityY -= nudgeSpeed;
									((Fish)otherFish).velocityY += nudgeSpeed;
								} else {

									this.velocityY += nudgeSpeed;
									((Fish)otherFish).velocityY -= nudgeSpeed;
								}
							}

						}
					}
				}
			}

			if (allottedMovementBox.contains(predictedHitbox) && can) {
				// System.out.println("I can move!!!");

				moveByAmount(velocityX, velocityY);
				deltaX = velocityX;
				deltaY = velocityY;

			} else {
				// System.out.println("Ican'tmovebro");
				velocityX = 0;
				velocityY = 0;
				deltaX = 0;
				deltaY = 0;
			}

			velocityX *= 0.95;
			velocityY *= 0.95;

			if (Math.abs(velocityX) < 0.1 && Math.abs(velocityY) < 0.1) {
				velocityX = 0;
				velocityY = 0;

			}
	}

}