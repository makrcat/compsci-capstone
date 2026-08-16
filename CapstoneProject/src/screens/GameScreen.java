package screens;

import java.util.ArrayList;
import java.util.List;

import core.*;
import processing.core.PApplet;
import processing.core.PImage;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

import sprites.*;

/**
 * The gameScreen class represents the main container for all
 * elements of the game world. It manages and updates game objects such
 * as the player, blocks, danger elements, and checkpoints. The class
 * also tracks the player's status, game state (e.g., if its paused or
 * game over), and provides references to all interactive and
 * non-interactive components currently present in the game
 * environment.
 * @author Sierra Ni
 * @author Sunnie Gao
 * @author Leshui Feng
 * 
 *
 * 
 * 
 **/

public class GameScreen extends Screen {

	private DrawingSurface surface;
	private GameImage mark;

	private GameImage innerFish;
	private GameImage outlineFish; 
	private GameImage half_a_fish;

	private Player player;
	private ArrayList<Sprite> obstacles;

	private Checkpoint currentCheckpoint;

	private static final double characterFractionOfWindow = 0.2; // Bigger = panning happens closer to the edge of
																	// window. 1 = right at edge, 0 = panning happens
																	// always
	private static final double panningLag = 10; // Bigger = follow char more slowly. 1 = immediately pan

	private static long stopwatchStartTime = -1;
	private static boolean stopwatchRunning = false;
	private int counter;

	private GameImage g;
	private PImage bgImage;

	private static long elapsed;

	private Octopus octopus;
	private Castle castle;

	/**
	 * Constructs a new GameScreen
	 * 
	 * @param surface the drawing surface used to render the game content
	 */
	public GameScreen(DrawingSurface surface) {
		super();
		this.surface = surface;
		counter = 2;

	}

	// The statements in the setup() function
	// execute once when the program begins
	/**
	 * Setups the screen by loading in all of the elements in the level, creating
	 * the checkpoints, and spawning the player in the level. This code executes
	 * once the program begins
	 */

	public void setup() {
		setupLevel();
		spawnNewPlayer();
		setupOctopus();
		setupCastle();
		startStopwatch();

		innerFish = new GameImage(surface, "innerfish.png");
		outlineFish = new GameImage(surface, "outlinefish.png");
		half_a_fish = new GameImage(surface, "half_fish.png");
		
		mark = new GameImage(surface, "warningSign.png");
		
		// load this first?
	}

	/**
	 * Spawns a new player into the level at the very bottom of the screen
	 */
	public void spawnNewPlayer() {
		int x = 400, y=3600+3430;
		player = new Player(surface, surface.loadImage("img/player.png"), x, y, 40, 60);
	}

	/**
	 * Sets up all of the obstacles in the level, creates the checkpoint, and sets up the images
	 */
	public void setupLevel() {
		obstacles = Loader.loadLevel(surface, "sea_map_update.png");
		g = new GameImage(surface, "sea_map_background.png");

		bgImage = g.getImage();

		createCheckpoint();
	}

	/**
	 * Loads the checkpoint image in the level
	 */
	public void createCheckpoint() {
		PImage img = surface.loadImage("img/checkpoint.png");
		Checkpoint checkpoint = new Checkpoint(surface, img, 0, 3600+3500, 1900, 100);

		currentCheckpoint = checkpoint;
		obstacles.add(checkpoint);
		

	}
	
	

	/**
	 * Creates a castle object and adds it as a obstacles
	 */
	public void setupCastle() {
		castle = new Castle(surface, 100, 500, 1, 500);
		obstacles.add(castle);

	}

	


	/**
	 * Draws a health bar on the bottom edge of the screen based on the player's current health
	 */
	public void drawHealthBar(PApplet s) {
	    int heartWidth = 60;
	    int heartHeight = 50;
	    
	    int padding = 5; 
	    int numHearts = 3; 
	  
	    int healthBarWidth = numHearts * heartWidth + (numHearts - 1) * padding;
	    int healthBarHeight = heartHeight;
	  
	    int startX = s.width - healthBarWidth - 20;
	    int startY = s.height - healthBarHeight - 20;

	    PImage innerFishimg = innerFish.getImage();
	    PImage outlineFishimg = outlineFish.getImage();
	    PImage half_fish_img = half_a_fish.getImage();
	  
	    for (int i = 0; i < numHearts; i++) {
	       
	        if (i < player.getHealth()) {
	            
	            if (player.getHealth() - i >= 1) {
	              
	                s.image(innerFishimg, startX + i * (heartWidth + padding), startY, heartWidth, heartHeight);
	                
	            } else {
	              
	            	s.image(half_fish_img, startX + i * (heartWidth + padding), startY, heartWidth / 2, heartHeight);

	            }
	        }

	        s.image(outlineFishimg, startX + i * (heartWidth + padding), startY, heartWidth, heartHeight);
	    }
	}


	
	public Checkpoint getCheckpoint() {
		return currentCheckpoint;
	}

	public void startStopwatch() {
		stopwatchStartTime = System.currentTimeMillis();
		stopwatchRunning = true;
	}


	/**
	 * Creates a stopwatch that formats the time into hours, minutes, seconds, and milliseconds
	 * if stopwatch is not running it returns "0000:00:00.000" 
	 * @return the formatted stopwatch time as a string
	 */
	public static String getStopwatchDisplay() {
		if (!stopwatchRunning)
			return "0000:00:00.000";

		elapsed = System.currentTimeMillis() - stopwatchStartTime;
		long hours = elapsed / (1000 * 60 * 60);
		elapsed %= (1000 * 60 * 60);
		long minutes = elapsed / (1000 * 60);
		elapsed %= (1000 * 60);
		long seconds = elapsed / 1000;
		long millis = elapsed % 1000;

		return String.format("%04d:%02d:%02d.%03d", hours, minutes, seconds, millis);
	}

	public void drawStopwatch() {
		surface.fill(255); // white
		surface.textSize(20);
		surface.text(getStopwatchDisplay(), (float) surface.getVisibleSpaceX() + 1050,
				(float) surface.getVisibleSpaceY() + 100);
	}
	
	
	/**
	 * creates the image of the exclamation mark warning the player of the upcoming danger
	 */
	public void displayWarning() {
		
		surface.image(mark.getImage(), 0, (float)(player.getY()), 50, 50);

	}

	

	/**
	 * Draws all of the contents of the screen, to put designs, blocks, visual elements,
	 * etc on the screen 
	 * Manages player movement and collisions, updating the game state, and screen switching
	 */

	public void draw() {


		updatePositions(); 

		surface.pushMatrix();
		surface.translate((float) -surface.getVisibleSpace().getX(), (float) -surface.getVisibleSpace().getY());
		// surface.background(54, 115, 168);

		surface.image(bgImage, 0, 0, 1200, 7200);

		slideWorldToImage(getPlayer());
	
		for (Sprite s : obstacles) {
			Rectangle2D.Double a = surface.getVisibleSpace();

			Rectangle2D.Double now = new Rectangle2D.Double(a.getX(), a.getY(), a.getWidth(), a.getHeight());

			if (s.getImagebox().intersects(now)) {
				s.draw();

			}
			
		
			 if (s instanceof Jellyfish) {
				Jellyfish jellyfish = (Jellyfish) s; 
				Rectangle2D.Double damageHitbox = jellyfish.getDamageHitbox();
				
		
				surface.stroke(255, 0, 0, 75);
	
				surface.rect((float) damageHitbox.getX(), (float) damageHitbox.getY(),
				       (float) damageHitbox.getWidth(), (float) damageHitbox.getHeight());
			}
			 
			else if (s instanceof UFO) {
				UFO ufo = (UFO) s; 
				Rectangle2D.Double damageHitbox = ufo.getDamageHitbox();
				
				surface.stroke(255, 0, 0, 75);

				surface.rect((float) damageHitbox.getX(), (float) damageHitbox.getY(),
				       (float) damageHitbox.getWidth(), (float) damageHitbox.getHeight());
			}
		}
	
		/*String strSec = getStopwatchDisplay().substring(8, 10);
		int second = Integer.parseInt(strSec);*/
		long elapsedMillis = System.currentTimeMillis() - stopwatchStartTime;
		int totalSeconds = (int)(elapsedMillis / 1000);
		int secondForLogic = totalSeconds - 30;

		// System.out.println(second + ""); NO STOP
		if(secondForLogic >= 0) {
		 if ((totalSeconds-30) %10 == 9) {
			 displayWarning();
		 }
		if (totalSeconds % 10 != 0) {
			counter = 0;
		} else {
			if (counter == 0) {
				octopus.moveToLocation(0, player.getY());
				counter = 1;
			}

		}
		}
		
	

		

		// System.out.println("-------\n\n I drew " + draws + " things
		// \n\n\n------\n\n\n\n");

		player.draw();
		currentCheckpoint.draw();
		drawStopwatch();

		surface.popMatrix();
		
		
		drawHealthBar(surface);
		
		if (player.shouldSwitch()) {
			EndScreen.setEndtime(getStopwatchDisplay());
			surface.switchScreen(ScreenSwitcher.END_SCREEN);
			
		}
	

	}

	public Player getPlayer() {
		return player;
	}
	/**
	 * Initializes the octopus object, sets its properties, and adds it to the list of obstacles.
	 */
	public void setupOctopus() {
		octopus = new Octopus(surface, 0, -1, 1, Loader.BLOCKS_HEIGHT, 0, 15, Screen.SCREEN_WIDTH);
		obstacles.add(octopus);

	}
	
	public void addBubble(Bubble bub) {
		obstacles.add(bub);
	}
	
	/**
	 * Moves the player based on what keys are pressed and makes MovingBlocks move
	 */
	public void updatePositions() {

		if (surface.isJustPressed(KeyEvent.VK_UP) || surface.isPressed(KeyEvent.VK_W)) {
			getPlayer().jump();
			surface.clearJustPressedKeys();
		}
		if (surface.isPressed(KeyEvent.VK_DOWN) || surface.isPressed(KeyEvent.VK_S)) {
			// getPlayer().moveInLimits(this, 0, 5);
		}
		if (surface.isPressed(KeyEvent.VK_LEFT) || surface.isPressed(KeyEvent.VK_A)) {
			getPlayer().walk(-1);
		}
		if (surface.isPressed(KeyEvent.VK_RIGHT) || surface.isPressed(KeyEvent.VK_D)) {
			getPlayer().walk(1);
		}


		for (Sprite o : obstacles) {
			if (o instanceof MovingBlock) {
				((MovingBlock) o).act(obstacles);

			}
		}

		player.act(obstacles);

	}

	// notes: movingBlock first, and then if anything else intersects the player,
	// make it disregard any movement

	/**
	 * Slowly adjusts adjusts the screen as the player moves to ensure side
	 * scrolling
	 * 
	 * @param img the img of the player
	 */
	public void slideWorldToImage(Sprite img) {
		Point2D.Double center = img.getCenter();
		if (!surface.getCharacterSpace().contains(center)) {
			double newX = surface.getVisibleSpace().getX();
			double newY = surface.getVisibleSpace().getY();

			if (center.getX() < surface.getCharacterSpace().getX()) {
				newX -= (surface.getCharacterSpace().getX() - center.getX()) / panningLag;
			} else if (center.getX() > surface.getCharacterSpace().getX() + surface.getCharacterSpace().getWidth()) {
				newX += (center.getX() - (surface.getCharacterSpace().getX() + surface.getCharacterSpace().getWidth()))
						/ panningLag;
			}

			if (center.getY() < surface.getCharacterSpace().getY()) {
				newY -= (surface.getCharacterSpace().getY() - center.getY()) / panningLag;
			} else if (center.getY() > surface.getCharacterSpace().getY() + surface.getCharacterSpace().getHeight()) {
				newY += (center.getY() - surface.getCharacterSpace().getY() - surface.getCharacterSpace().getHeight())
						/ panningLag;
			}
			newX = Math.max(newX, 0);
			newY = Math.max(newY, 0);
			newX = Math.min(newX, Loader.actualMapWidth - surface.getVisibleSpace().getWidth());
			newY = Math.min(newY, Loader.actualMapHeight - surface.getVisibleSpace().getHeight());

			surface.getVisibleSpace().setRect(newX, newY, surface.getVisibleSpace().getWidth(),
					surface.getVisibleSpace().getHeight());
			surface.getCharacterSpace().setRect(
					surface.getVisibleSpace().getX()
							+ surface.getVisibleSpace().getWidth() * (1 - characterFractionOfWindow) * 0.5,
					surface.getVisibleSpace().getY()
							+ surface.getVisibleSpace().getHeight() * (1 - characterFractionOfWindow) * 0.5,
					surface.getVisibleSpace().getWidth() * characterFractionOfWindow,
					surface.getVisibleSpace().getHeight() * characterFractionOfWindow);
		}
	}
}
