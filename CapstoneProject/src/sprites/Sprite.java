package sprites;

import java.awt.Rectangle;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;
import java.awt.geom.Rectangle2D;

import processing.core.PApplet;

/**
 * Represents something on the screen. It has a position, size,and hitboxes
 * @author Leshui Feng
 * 
 * 
 */

public abstract class Sprite {

	// FIELDS
	private Rectangle2D.Double hitbox = new Rectangle2D.Double();
	private Rectangle2D.Double imagebox = new Rectangle2D.Double();
	private double mapX, mapY;
	private double width, height;

	protected PApplet SURFACE;
	protected boolean shouldDrawHb;
	/**
	 * Constructs a new Sprite
	 * 
	 * @param surface the PApplet drawing surface that is used
	 * @param mapX the x-coordinate of the sprite’s position on the map
	 * @param mapY the y-coordinate of the sprite’s position on the map
	 * @param w the width of the sprite
	 * @param h the height of the sprite
	 */
	public Sprite(PApplet surface, double mapX, double mapY, double w, double h) {
		this.SURFACE = surface;
		this.mapX = mapX;
		this.mapY = mapY;
		this.width = w;
		this.height = h;
		updateDimensions();
		
		shouldDrawHb = true;

	}

	public void setWidth(double w) {
		width = w;
		updateDimensions();
	}

	public void setHeight(double h) {
		height = h;
		updateDimensions();
	}

	public double getWidth() {
		return width;
	}

	public double getHeight() {
		return height;
	}

	public void setX(double x) {
		mapX = x;
		updateDimensions();
	}

	public void setY(double y) {
		mapY = y;
		updateDimensions();
	}

	public double getX() {
		return mapX;
	}

	public double getY() {
		return mapY;
	}

	public Rectangle2D.Double getHitbox() {
		return hitbox;
	}

	private void updateDimensions() {
		updateHitbox();
		updateImagebox();
	}

	protected void updateHitbox() {

		hitbox.setRect(mapX, mapY, width, height);

	}

	public Rectangle2D.Double getImagebox() {
		return imagebox;
	}

	protected void updateImagebox() {
		imagebox.setRect(mapX, mapY, width, height);
	}

	protected void drawHitbox() {
		
		if (shouldDrawHb) {
			double hx = hitbox.getX();
			double hy = hitbox.getY();
	
			SURFACE.noFill();
			SURFACE.stroke(255, 255, 255, 75);
			SURFACE.strokeWeight(2);
			SURFACE.rect((float) hx, (float) hy, (float) hitbox.getWidth(), (float) hitbox.getHeight());
		}
	}

	public abstract void draw();

	/**
	 * Moves this sprite to the location specified by the parameters
	 * 
	 * @param x coordinate of new location
	 * @param y coordinate of new location
	 */

	public void moveToLocation(double x, double y) {
		mapX = x;
		mapY = y;
		updateDimensions();
	}

	/**
	 * Moves sprite by the amount specified in the parameter
	 * 
	 * @param x horizontal amount to move by
	 * @param y vertical   amount to move by
	 */

	public void moveByAmount(double x, double y) {
		this.mapX += x;
		this.mapY += y;
		updateDimensions();
	}

	// Utility method to keep something inside the window
	public static void applyWindowLimits(double[] coords, int windowWidth, int windowHeight, int width, int height) {
		coords[0] = Math.min(coords[0], windowWidth - width);
		coords[1] = Math.min(coords[1], windowHeight - height);
		coords[0] = Math.max(0, coords[0]);
		coords[1] = Math.max(0, coords[1]);

	}

	public void moveInLimits(Rectangle2D.Double limits, double x, double y) {
		double newX = mapX + x;
		double newY = mapY + y;
		if (limits.contains(new Rectangle2D.Double(newX, newY, width, height))) {
			mapX = newX;
			mapY = newY;
		}
	}

	public boolean intersects(Sprite other) {
		return hitbox.intersects(other.getHitbox());
		// how come. .hitbox works for other
	}

	public boolean intersectsRect(Rectangle rect) {
		return this.hitbox.intersects(rect);
	}

	public Point2D.Double getCenter() {
		double centerX = this.getX() + (this.getWidth() / 2);
		double centerY = this.getY() + (this.getHeight() / 2);
		return new Point2D.Double(centerX, centerY);
	}

}
