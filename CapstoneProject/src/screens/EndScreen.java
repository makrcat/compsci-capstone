package screens;

import java.awt.Rectangle;




/** 
 * Displays a congratulations message when the player reaches the end of the level
 * @author Sierra Ni
 * @author Sunnie Gao
 *
 */

import core.DrawingSurface;
import core.GameImage;
import processing.core.PImage;

public class EndScreen extends Screen {
	private DrawingSurface surface;
	private GameImage g;
	private PImage bgImage;
	private static String endtime;
	/**
	 * Constructs a new EndScreen
	 * 
	 * @param surface the drawing surface used to render the game content
	 */
	public EndScreen(DrawingSurface surface) {
		super();
		this.surface = surface;
}
	
	public void setup() {
		g = new GameImage(surface, "congratulations.png");

		bgImage = g.getImage();
		
	}
	
	/**
	 *
	 * @param str time when the player completes the game
	 */
	public static void setEndtime(String str) {
		endtime = str;
	}
	/**
	 * Draws the contents of the screen, to put designs, blocks, visual elements,
	 * etc on the screen Subclasses will override this to draw different things
	 */
	public void draw() {
		surface.background(255, 255, 255);

		surface.redraw();
		surface.image(bgImage, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
		surface.text("in " + endtime, SCREEN_WIDTH/2 - 90,SCREEN_HEIGHT/2 + 100);

	}
}
