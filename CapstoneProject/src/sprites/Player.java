package sprites;

import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;

import java.awt.geom.Rectangle2D;
import java.util.List;

import core.GameImage;
import core.Loader;
import processing.core.PApplet;
import processing.core.PImage;
import screens.GameScreen;
import screens.Screen;

/**
 * Sprite that the user moves around. It interacts with all the other elements in the game and
 * is controlled by the arrow keys. Player can double jump and respawns once its health reaches zero.
 * @author Sierra Ni
 * @author Leshui Feng
 * @author Sunnie Gao
 * 
 *          
 */
public class Player extends Sprite {

	private boolean sword = false;
	private boolean hitAlreadyUFO = false;
	private boolean drawInstrucPanel = false;
	private boolean swordC = false;
	private PImage sw;
	
	
	
	private static final double GRAVITY = 2;
	private static final double FRICTION = 1;

	private double health = 3;

	private boolean ouch = false;
	private int spawnedBubble_first_time = 0;

	private boolean hitAlready;

	private double xVel, yVel;
	private boolean onGround;
	private int jumpCount;
	private PImage image;
	private boolean shouldSwitch;
	
	private PImage instruction;
	/**
     * Constructs a Player object and initializes its properties 
     * 
     * @param surface the PApplet surface used
     * @param img the image representing the player sprite
     * @param x initial x-coordinate of the player
     * @param y initial y-coordinate of the player
     * @param w width of the player sprite
     * @param h height of the player sprite
     */
	public Player(PApplet surface, PImage img, int x, int y, int w, int h) {
		super(surface, x, y, w, h);

		this.image = img;
		sw = (new GameImage(SURFACE, "sword.png")).getImage(); 
		instruction = (new GameImage(SURFACE, "instruc2.png")).getImage(); 
		shouldSwitch  = false;
		
		getHitbox().setRect(x, y, w, h);
		this.xVel = 0;
		this.yVel = 0;
		this.onGround = false;
		this.jumpCount = 0;
	}

	public double getHealth() {
		return health;
	}

	public void moveToLocation(double x, double y) {
		setX(x);
		setY(y);
	}
	/**
	 * Ensures that the object's position stays within the window boundaries.
	 * Adjusts the x and y coordinates to prevent the object from moving outside the visible window.
	 *
	 * @param windowWidth the width of the window
	 * @param windowHeight the height of the window
	 */
	public void applyWindowLimits(int windowWidth, int windowHeight) {
		setX(Math.min(getX(), windowWidth - getWidth()));
		setY(Math.min(getY(), windowHeight - getHeight()));
		setX(Math.max(0, getX()));
		setY(Math.max(0, getY()));
	}
	/**
	 * Moves the object by the given x and y amounts only if the new position stays within the map boundaries. Otherwise, 
	 * prevents the object from moving outside the limits of the game world.
	 *
	 * @param x the change in x position
	 * @param y the change in y position
	 */
	public void moveInLimits(double x, double y) {
		double newX = getX() + x;
		double newY = getY() + y;
		Rectangle2D.Double newLimits = new Rectangle2D.Double(0.0, 0.0, Loader.actualMapWidth, Loader.actualMapHeight);

		if (newLimits.contains(new Rectangle2D.Double(newX, newY, getWidth(), getHeight()))) {
			setX(newX);
			setY(newY);
		}
	}

	public Player getPlayer() {
		return this;
	}

	public void walk(int dir) {
		if (dir == -1) {
			xVel = -5;
		}

		if (dir == 1) {

			xVel = 5;
		}
	}
	/**
	 * Makes the object jump by setting its vertical velocity, at max. twice in a row before resetting
	 */
	public void jump() {
		if (jumpCount < 2) {
			yVel = -25;
			jumpCount++;
		}
	}


	public void changeHealth(double amt) {
		health += amt;
	}
	/**
	 * Handles interactions with a sprite based on its type. 
	 * If the sprite is an Octopus, reduces health and applies vertical velocity unless the sword is equipped. 
	 * If it is a Chest, grants the sword. 
	 * If it is an Instruc, shows the instruction panel. 
	 * If it is a Castle, sets the screen to switch.
	 *
	 * @param b the sprite to check
	 * @param ob the list of obstacles
	 */
	private void check(Sprite b,List<Sprite> ob) {
		
		
		if (b instanceof Octopus) {
			if (!sword) {
				ouch = true;
				health -= 1;
				yVel += 80;
				//xVel += 30;
			}
			
		} else if (b instanceof Chest) {

				sword = true;
				swordC = true;

		} else if (b instanceof Instruc) {
			drawInstrucPanel = true;
		} else if (b instanceof Castle) {
			shouldSwitch = true;
		}
		
		
	}
	/**
	 * Makes mario do everything that he should do without any keys being pressed
	 * (such as fall to the ground) This involves: - applying forces to his
	 * velocities - applying his velocities to his position - checking for
	 * collisions
	 * 
	 * @param obstacles Other sprites that mario could collide with (the platforms)
	 *
	 */
	public void act(List<Sprite> obstacles) {
		swordC = false;
		onGround = false;
		
		yVel += GRAVITY; // update velocities

		moveByAmount(xVel, 0); // AUTO updates hitbox
		double dX = 0;
		double dY = 0;

		if (health <= 0) {
			health = 3;
			moveToLocation(400, 7000);
		}

		hitAlready = false;

		Bubble addedBubble = null;

		for (Sprite b : obstacles) {

			if (b instanceof BubbleSpawner) {
				if (((BubbleSpawner) b).getOuterBox().intersects(getHitbox())) {
			
						addedBubble = ((BubbleSpawner) b).spawnBubble();
						spawnedBubble_first_time ++;
					}
			
			}

			if (b instanceof Jellyfish) {
				if (((Jellyfish) b).getDamageHitbox().intersects(getHitbox())) {
					health -= 0.5;

					hitAlready = true;

					if (xVel > 0) {
						xVel += 50;
					} else {
						xVel -= 50;
					}

					ouch = true;

				}

			}
			
			if (b instanceof UFO) {
				if (((UFO) b).getDamageHitbox().intersects(getHitbox())) {
					health -= 0.5;

					hitAlreadyUFO = true;

					if (xVel > 0) {
						xVel += 25;
					} else {
						xVel -= 25;
					}

					ouch = true;

				}

			}

			if (this.intersects(b)) {

				moveByAmount(-xVel, 0);
				xVel = 0;
				
				check(b, obstacles);

				if (b instanceof MovingBlock) {
					MovingBlock bloc = (MovingBlock) b;
					dX = bloc.getDeltaX();

					moveByAmount(dX, 0);

				}

				

			}

		}

		moveByAmount(0, yVel);

		for (Sprite b : obstacles) {

			if (b instanceof BubbleSpawner) {
				if (((BubbleSpawner) b).getOuterBox().intersects(getHitbox())) {
					
					addedBubble = ((BubbleSpawner) b).spawnBubble();
					
					if (spawnedBubble_first_time != 1)  {
							
						
	
							spawnedBubble_first_time++;
					}

				}
			}

	
			if (!hitAlready && b instanceof Jellyfish) {
				if (((Jellyfish) b).getDamageHitbox().intersects(getHitbox())) {
					health -= 0.5;
					yVel += 25;

					ouch = true;

				}
			}
			
			if (b instanceof UFO) {
				if (!hitAlreadyUFO && ((UFO) b).getDamageHitbox().intersects(getHitbox())) {
					health -= 0.5;

					if (xVel > 0) {
						xVel += 25;
					} else {
						xVel -= 25;
					}

					ouch = true;

				}

			}

			

			if (this.intersects(b)) {

				if (yVel > 0) {
					onGround = true;
					jumpCount = 0;
				}

				check(b, obstacles);
				
				moveByAmount(0, -yVel);
				yVel = 0;
				
				if (b instanceof MovingBlock) {
					MovingBlock bloc = (MovingBlock) b;

					dY = bloc.getDeltaY();
					moveByAmount(0, dY);
					
					if (bloc instanceof Bubble) {
						System.out.println("What");
					}

					if (bloc.getType().equals("crate")) {
						
						((Crate) bloc).setSinking(true);
						((Crate) bloc).down = true;
					// this used to have a moveByAmount which made the player move double the y speed 
						// and subsequently glitch into a crate
					}
				} 

				
			}
		}

		if (getHitbox().getX() < 0 || getHitbox().getX() + getHitbox().getWidth() > Screen.SCREEN_WIDTH) {
			moveByAmount(-xVel, 0);
			xVel = 0;
		}
		if (getHitbox().getY() < 0) {
			moveByAmount(0, -yVel);
			yVel = 0;
		}

		if (onGround) {
			if (xVel > 0) {
				xVel -= FRICTION;
				if (xVel < 0) {
					xVel = 0;
				}
			}
			if (xVel < 0) {
				xVel += FRICTION;
				if (xVel > 0) {
					xVel = 0;
				}
			}
		}

		if (addedBubble != null && spawnedBubble_first_time == 1) {
			obstacles.add(addedBubble);
			System.out.println("Added bub");
			
			spawnedBubble_first_time = 2;
			
		} else if (addedBubble != null) {
			addedBubble.resetSelf();
		}

	}
	
	public void drawSword() {
		SURFACE.image(sw, (float) getX()-40, (float) getY()+5, 50, (float) 50);
		
		if (swordC) {
			SURFACE.text("octopus immunity :)", (float) getX() - 50, (float) getY() - 15);
		}
	}
	
	public void drawInstrucPanel() {
		SURFACE.image(instruction, 100, 3600 + 3200, 395, 261);
	
	}
	
	public boolean shouldSwitch() {
		return shouldSwitch;
	}
	
	

	@Override
	public void draw() {
		SURFACE.image(image, (float) getX(), (float) getY(), (float) getWidth(), (float) getHeight());
		drawHitbox();
		
		if (sword) drawSword();
		if (drawInstrucPanel) drawInstrucPanel();
			
		if (ouch) {
			SURFACE.text("ouch!", (float) getX(), (float) getY());
			ouch = false;
		}

	}

}