package core;

import processing.core.PApplet;

/**
 * Starts running the program
 */

public class Main {

	public static void main(String[] args) {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[] { "" }, drawing);
		drawing.windowResizable(true);

	}

}
