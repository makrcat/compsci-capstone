package sprites;

import java.awt.geom.Rectangle2D;
import java.util.List;

import processing.core.PApplet;

/**
 * A block that spawns bubbles and initializes a Bubble object slightly below it's
 * location.
 * @author Leshui Feng
 * 
 */
public class BubbleSpawner extends Block {
	

	Bubble bubble;
	Rectangle2D.Double outerRect;


	
	/**
	 * Constructs a BubbleSpawner object
	 *
	 * @param surface the PApplet surface used for drawing
	 * @param mapX the x-coordinate of the spawner on the map
	 * @param mapY the y-coordinate of the spawner on the map
	 * @param segments the number of segments that make up the spawner
	 * @param height the height of the spawner
	 * 
	 * @param surface
	 * @param mapX x-coordinate
	 * @param mapY y-coordinate
	 * @param segments number of segments in the bubble spawner
	 * @param height height of the bubble spawner 
	 */
	public BubbleSpawner(PApplet surface, double mapX, double mapY, int segments, double height) {
		super(surface, "spawner", mapX, mapY, segments, height);
		bubble = new Bubble(surface, mapX, mapY + 20, 1, 50);
	
	}
	
	protected void updateHitbox() {
		int outer = 0;
		// this technically runs inside of the super
		

		getHitbox().setRect(getX() + outer, getY() + outer, getWidth() - outer * 2, getHeight() - outer * 2);
		if (outerRect != null) {
			outerRect.setRect(getX() - 1, getY() - 1, getHitbox().getWidth() + 2, getHeight() + 2);
		} else {
			outerRect = new Rectangle2D.Double(getX() - 1, getY() - 2, getHitbox().getWidth() + 2, getHeight() + 2);
		}
	}
	
	public Rectangle2D.Double getOuterBox() {
		return outerRect;
	}
	
	public boolean notWithin(Sprite s) {
		return (s.getHitbox().intersects(outerRect));
	}
	
	public Bubble spawnBubble() {
		
		bubble.setX(getX());
		bubble.setY(getY() + 20);
		
		return bubble;
	}
	
	
}
