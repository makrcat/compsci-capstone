package screens;

import java.awt.Point;
import java.awt.Rectangle;
import core.DrawingSurface;
import core.GameImage;
import processing.core.PImage;

/**
 * 
 * Displays the credits and acknowledgments of the game.
 * @author Sierra Ni
 * @author Sunnie Gao
 * @author Leshui Feng 
 *
 */

public class CreditScreen extends Screen {

	private DrawingSurface surface;
	private Rectangle button;
	private GameImage g;
	private PImage bgImage;
	/**
	 * Constructs a new creditScreen
	 * 
	 * @param surface the drawing surface used to render the game content
	 */
	public CreditScreen(DrawingSurface surface) {
		super();
		this.surface = surface;
		button = new Rectangle(SCREEN_WIDTH/2 + 200, 700, 300, 80);

	}

	/**
	 * Draws the contents of the screen, to put designs, blocks, visual elements,
	 * etc on the screen Subclasses will override this to draw different things
	 */
	public void draw() {
		surface.background(255, 255, 255);

		surface.redraw();
		surface.image(bgImage, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
		surface.rect(button.x, button.y, button.width, button.height);
		surface.fill(0);
		surface.textSize(20);
		surface.text("return", SCREEN_WIDTH/2 + 320, 740);
	}

	public void setup() {
		g = new GameImage(surface, "Credits.png");

		bgImage = g.getImage();
		
	}
	
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX, surface.mouseY));

		if (button.contains(p)) {
			surface.switchScreen(ScreenSwitcher.STARTING_SCREEN);

		}

	}
}
