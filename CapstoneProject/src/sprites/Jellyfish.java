package sprites;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import processing.core.PApplet;

/**
 * Moving block with an image of a Jellyfish. It moves randomly. The player can stand on the top
 * of the Jellyfish but the stingers on the bottom with hurt the player.
 * @author Leshui Feng
 * 
 */
public class Jellyfish extends MovingBlock {
	private double velocityX = 0, velocityY = 0;
	private Rectangle2D.Double allottedMovementBox;
	
	
	Rectangle2D.Double predictedHitbox = new Rectangle2D.Double(0, 0, 0, 0);
	Rectangle2D.Double leavePlayerRoom = new Rectangle2D.Double(0, 0, 0, 0);
	
	Rectangle2D.Double damageHb = new Rectangle2D.Double(0, 0, 0, 0);

	public Jellyfish(PApplet surface, String type, double mapX, double mapY, int segments, double height,
			int direction, double speed, double rangex, double rangey) {

		super(surface, type, mapX, mapY, segments, height, direction, speed, rangex, rangey);

		this.allottedMovementBox = new Rectangle2D.Double();
		allottedMovementBox.setRect(
			getX() - ((rangex - getWidth()) / 2),
			getY() - ((rangey - getHeight()) / 2),
			rangex, rangey
		);
	}
	
	public Rectangle2D.Double getDamageHitbox() {
		return damageHb;
	}
	
	@Override
	protected void updateHitbox() {
		getHitbox().setRect(getX(), getY() + 4, getWidth(), getHeight()-70);
	}


	@Override
	/**
	 * Makes the Jellyfish move randomly inside a set x and y range
	 */
	public void act(ArrayList<Sprite> sprites) {
		
		if (velocityX == 0 && velocityY == 0) {
			double angle = Math.toRadians(-100 + Math.random() * 200);
			double baseMagnitude = 1 + Math.random() * 2;

			double vy = Math.sin(angle);
			if (vy < 0) {
				baseMagnitude *= 1.5;
			} else {
				baseMagnitude *= 0.5;
			}

			velocityX = Math.cos(angle) * baseMagnitude;
			velocityY = vy * baseMagnitude;
		}

		double nextX = getX() + velocityX;
		double nextY = getY() + velocityY;

		predictedHitbox.setRect(nextX, nextY, getWidth(), getHeight());
		leavePlayerRoom.setRect(nextX, nextY - 60, getWidth(), getHeight() + 60);
		
		damageHb.setRect(getX(), getY() + 40, getWidth(), getHeight() - 40);
		
		boolean can = true;

		for (Sprite an : sprites) {
			if (an == this) continue;
	
			if (an instanceof MovingBlock) {
				if (leavePlayerRoom.intersects(an.getHitbox())) {
					if (an instanceof Jellyfish) {
						Jellyfish otherJelly = (Jellyfish) an;

						Rectangle2D.Double thisHitbox = this.getHitbox();
						Rectangle2D.Double otherHitbox = otherJelly.getHitbox();

						if (thisHitbox.intersects(otherHitbox)) {
							double nudgeSpeed = 2;

							if (thisHitbox.getCenterY() < otherHitbox.getCenterY()) {
								this.velocityY -= nudgeSpeed;
								otherJelly.velocityY += nudgeSpeed;
							} else {
								this.velocityY += nudgeSpeed;
								otherJelly.velocityY -= nudgeSpeed;
							}
						}
					}
				}
			}
		}

		if (allottedMovementBox.contains(predictedHitbox) && can) {
			moveByAmount(velocityX, velocityY);
			deltaX = velocityX;
			deltaY = velocityY;
		} else {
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
