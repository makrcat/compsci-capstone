package screens;

import java.awt.Point;
import java.awt.Rectangle;

import core.*;

/**
 * The StartingScreen class is a class that extends Screen.
 * It is the screen that the player first sees as soon as they run the game
 *
 * @author Sunnie Gao 
 * @author Leshui Feng
 * @author Sierra Ni
 */

public class StartingScreen extends Screen {

	private DrawingSurface surface;

	private Rectangle button2, button3, button4;

	private boolean play_hovered = false, cred_hovered = false, save_hovered = false;

	private Animation startingAnimation;

	private GameImage clip, clip2, clip3;

	/**
	 * Constructs a StartingSCreen
	 * 
	 * @param surface the drawing surface used to render the game content
	 */

	public StartingScreen(DrawingSurface surface) {
		super();
		this.surface = surface;

		button2 = new Rectangle(530, 230, 300, 80);

		button3 = new Rectangle(530, 310, 300, 90);

		button4 = new Rectangle(530, 400, 300, 80);

	}

	@Override
	/**
	 * Setups the screen and animations by loading in all of the elements This code
	 * executes once the program begins
	 */

	public void setup() {
		startingAnimation = new Animation(surface, "starting", 3, 3); // 3 frames 3 fps

		clip = new GameImage(surface, "clip1.png");
		clip2 = new GameImage(surface, "clip2.png");
		clip3 = new GameImage(surface, "clip3.png");
		// load this first?
	}

	/**
	 * Draws the contents of the starting screen.
	 * 
	 * This method should handle rendering elements such as the background, title,
	 * and start button to the screen.
	 */
	public void draw() {

		surface.background(255, 255, 255);

		startingAnimation.draw(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

		if (play_hovered)
			clip.draw(750, 200);
		else if (cred_hovered)
			clip2.draw(800, 300);
		else if (save_hovered)
			clip3.draw(730, 420);

		surface.stroke(200, 200, 200, 50);
		surface.strokeWeight(2);

		surface.fill(200, 200, 200, 20);
		surface.rect(button2.x, button2.y, button2.width, button2.height);
		surface.rect(button3.x, button3.y, button3.width, button3.height);
		// String str = "CLICK";

		// float w = surface.textWidth(str);
		// surface.text(str, button2.x + button2.width/2 - w/2 , button2.y +
		// button2.height/2);

	}

	/**
	 * This method handles mouse press events on the starting screen, and detect if
	 * the user clicks the start button, and then transitions to the main game
	 * screen. If the user clicks the credit button, it transitions to the credit
	 * screen
	 */
	public void mousePressed() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX, surface.mouseY));

		if (button2.contains(p)) {

			// System.out.println("AAAAAswitch please");
			surface.switchScreen(ScreenSwitcher.GAME_SCREEN);
		}
		// if presses another button
		else if (button3.contains(p)) {
			surface.switchScreen(ScreenSwitcher.CREDITS_SCREEN);

		}

	}

	/**
	 * This method handles mouse when the mouse moves, and detects when it hovers
	 * over different buttons
	 */

	public void mouseMoved() {
		Point p = surface.screenCoordinatesToDrawingCoordinates(new Point(surface.mouseX, surface.mouseY));

		if (button2.contains(p))
			play_hovered = true;
		else
			play_hovered = false;

		if (button3.contains(p))
			cred_hovered = true;
		else
			cred_hovered = false;

		if (button4.contains(p))
			save_hovered = true;
		else
			save_hovered = false;
	}

}