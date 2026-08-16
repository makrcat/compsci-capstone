package core;

import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.Rectangle2D.Double;
import java.util.ArrayList;

import processing.core.PApplet;
import processing.core.PImage;
import screens.*;
import sprites.Player;
import sprites.Sprite;

/*
 * 〈๑꒡ᆽ꒡๑〉says:
 *  This class is not done!
 *  
 *  Changelog:
 *  - Sierra/Sunnie: create DrawingSurface.java
 *  - Leshui: add demo stuff and variables/methods pertaining to game
 */
/**
 * Surface that displays the screens and switches between them
 * @author Sierra Ni
 * @author Sunnie Gao
 */


public class DrawingSurface extends PApplet implements ScreenSwitcher {
	
	public static final int DRAWING_WIDTH = 1200, DRAWING_HEIGHT = 800;
	public static final int WINDOW_WIDTH = 1050, WINDOW_HEIGHT = 700;
	public float ratioX, ratioY;
	
	private ArrayList<Integer> keys;
	private ArrayList<Integer> justPressedKeys;
	
	private Rectangle2D.Double visibleSpace;  // Area of the level that we can see
	private Rectangle2D.Double characterSpace;  // Area of the window that the character can move freely in
	private static final double characterFractionOfWindow = 0.5;  // Bigger = panning happens closer to the edge of window. 1 = right at edge, 0 = panning happens always
	
	private Screen activeScreen;
	private ArrayList<Screen> screens;
	
	/**
	 * Constructs the DrawingSurface and initializes the screen system
	 * Also adds a
	 */
	public DrawingSurface() {
		
		screens = new ArrayList<Screen>();
		
		keys = new ArrayList<Integer>();
		justPressedKeys = new ArrayList<Integer>();
		
		
		StartingScreen start = new StartingScreen(this);
		screens.add(start);
		
		GameScreen game = new GameScreen(this);
		screens.add(game);
		
		CreditScreen credit = new CreditScreen(this);
		screens.add(credit);
		
		EndScreen end = new EndScreen(this);
		screens.add(end);
	
		
		activeScreen = screens.get(0);

	}
	
	public void settings() {
		setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
	}
	/**
	 * Initializes the game by setting up each screen and defining the visible space and character space for rendering.
	 */
	public void setup() {
		for (Screen s : screens)
			s.setup();
		visibleSpace = new Rectangle2D.Double(0,Loader.actualMapHeight-DRAWING_HEIGHT,DRAWING_WIDTH,DRAWING_HEIGHT);
		characterSpace = new Rectangle2D.Double(visibleSpace.getX()+visibleSpace.getWidth()*(1-characterFractionOfWindow)*0.5,visibleSpace.getY()+visibleSpace.getHeight()*(1-characterFractionOfWindow)*0.5,visibleSpace.getWidth()*characterFractionOfWindow,visibleSpace.getHeight()*characterFractionOfWindow);
	}	
			
	
	public Rectangle2D.Double getVisibleSpace(){
		return visibleSpace;
	}
	
	public double getVisibleSpaceX(){
		return visibleSpace.x;
	}
	public double getVisibleSpaceY(){
		return visibleSpace.y;
	}
	
	public Rectangle2D.Double getCharacterSpace(){
		return characterSpace;
	}
	
	/**
	 * Draws the current active screen and applies the necessary scaling based on window size.
	 * Also handles user input for switching screens.
	 */
	public void draw() {
		ratioX = (float)width/Screen.SCREEN_WIDTH;
		ratioY = (float)height/Screen.SCREEN_HEIGHT;

		push();
		
		scale(ratioX, ratioY);

		activeScreen.draw();
		
		pop();

		
		if (this.isPressed(KeyEvent.VK_ESCAPE)) {
			this.switchScreen(ScreenSwitcher.STARTING_SCREEN);
		}
	}
	
	public void keyPressed() {
		if (!keys.contains(keyCode)) {
			keys.add(keyCode);
			justPressedKeys.add(keyCode);
		}

		if (key == ESC)  // This prevents a processing program from closing on escape key
			key = 0;
	}
	
	public void clearJustPressedKeys() {
		justPressedKeys.clear();
	}
	
	public boolean isJustPressed(Integer code) {
		return justPressedKeys.contains(code);
	}

	public void keyReleased() {
		while(keys.contains(keyCode))
			keys.remove(Integer.valueOf(keyCode));
		
	}

	public boolean isPressed(Integer code) {
		return keys.contains(code);
	}
	
	public void mousePressed() {
		if (activeScreen != null) {
	        activeScreen.mousePressed();
	    }
	}
	
	public void mouseMoved() {
		activeScreen.mouseMoved();
	}
	
	public void mouseDragged() {
		activeScreen.mouseDragged();
	}
	
	public void mouseReleased() {
		activeScreen.mouseReleased();
	}
	/**
	 * Converts drawing space coordinates to screen space coordinates by applying the current scaling ratios
	 *
	 * @param drawing the point in drawing coordinates
	 * @return a new point in screen coordinates
	 */
	public Point drawingCoordinatesToScreenCoordinates(Point drawing) {
		return new Point((int)(drawing.getX()*ratioX), (int)(drawing.getY()*ratioY));
	}
	/**
	 * Converts screen space coordinates to drawing space coordinates by applying the current scaling ratios
	 *
	 * @param screen drawing the point in screen coordinates
	 * @return a new point in drawing coordinates
	 */
	public Point screenCoordinatesToDrawingCoordinates(Point screen) {
		return new Point((int)(screen.getX()/ratioX) , (int)(screen.getY()/ratioY));
	}

	@Override
	public void switchScreen(int i) {
		activeScreen = screens.get(i);
	}
		
}
