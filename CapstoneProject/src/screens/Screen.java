package screens;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import core.DrawingSurface;
import processing.core.PApplet;
import processing.core.PImage;
import sprites.Player;

/**
 * The Screen class represents the basic layout of a general screen
 * in the game. It contains basic properties like screen width and
 * height, as well as methods for setting up, drawing, and handling
 * mouse presses. Subclasses should override these methods to implement
 * specific types of behavior for each screen.
 * @author Sunnie Gao
 * 
 */

public abstract class Screen extends Rectangle2D.Double {

	public static final int SCREEN_WIDTH = 1200, SCREEN_HEIGHT = 800;

	/**
	 * Creates a screen with a set width and height
	 */
	public Screen() {
	}

	/**
	 * Setups the screen
	 */
	public void setup() {

	}

	/**
	 * Draws the contents of the screen, to put designs, blocks, visual elements,
	 * etc on the screen Subclasses will override this to draw different things
	 */
	public void draw() {

	}

	/**
	 * Handles what happens when you press the mouse
	 */
	public void mousePressed() {

	}

	/**
	 * Handles what happens when you move the mouse
	 */
	public void mouseMoved() {

	}

	/**
	 * Handles what happens when you drag the mouse
	 */
	public void mouseDragged() {

	}

	/**
	 * Handles what happens when you release the mouse
	 */
	public void mouseReleased() {

	}

	/**
	 * returns the height of the screen
	 */
	public double getHeight() {
		return SCREEN_HEIGHT;
	}

	/**
	 * returns the width of the screen
	 */
	public double getWidth() {
		return SCREEN_WIDTH;
	}

}
