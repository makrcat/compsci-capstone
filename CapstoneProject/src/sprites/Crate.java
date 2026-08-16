package sprites;

import java.util.ArrayList;

import processing.core.PApplet;

/**
 * Moving block that sinks when the player touches it
 * @author Leshui Feng
 * 
 */
public class Crate extends MovingBlock {

	private boolean sinking = false;
	public boolean down = false; // setter needed
	private int framesElapsed = 0;

	private double currentOffset;
	private double sinkSpeed = 5;
	private double riseSpeed = 2;
	private double maxSinkDepth = 50;

	private double ogY;
	 /**
     * Constructs a Crate that sinks over time as the player touches it
     *
     * @param surface the PApplet surface used
     * @param mapX the initial x-coordinate of the crate
     * @param mapY the initial y-coordinate of the crate
     * @param segments the number of segments of the crate
     * @param height the height of the crate
     * @param direction the direction of movement (0 = horizontal, 1 = vertical)
     * @param speed the speed at which the crate moves
     * @param range the range of movement for the crate
     */
	public Crate(PApplet surface, double mapX, double mapY, int segments, double height, int direction,
			double speed, double range) {
		super(surface, "crate", mapX, mapY, segments, height, direction, speed, range);
		this.ogY = mapY;
		this.shouldDrawHb = false;
	}

	public void setSinking(boolean sinking) {
		this.sinking = sinking;
		this.down = sinking; // start downward motion
	}

	@Override
	/**
	 * Makes the create sink when appropriate
	 */
	public void act(ArrayList<Sprite> sprites) {
		currentOffset = getY() - ogY;

		if (sinking && down) {
			if (currentOffset < maxSinkDepth) {
				setY(getY() + sinkSpeed);
				deltaY = sinkSpeed;
			} else {
				down = false;
				deltaY = 0;
				framesElapsed = 0;
			}
		} else if (sinking && !down) {
			framesElapsed += 1;
			if (framesElapsed >= 30) {
				sinking = false;
			}
		} else {
			if (currentOffset > 0) {
				setY(getY() - riseSpeed);
				deltaY = -riseSpeed;
			} else {
				deltaY = 0;
			}
		}
	}
}
