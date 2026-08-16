package core;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import processing.core.PApplet;
import sprites.*;

/**
 * Loads an image with different colored pixels and creates the sprites for the level
 * @author Leshui Feng
 * 
 */
public class Loader {
	private static ArrayList<Sprite> obstacles = new ArrayList<Sprite>();

	public static final int BLOCKS_HEIGHT = 50;

	public static int actualMapHeight = 7200;
	public static int actualMapWidth = 1200;

	// hard code the above probably. with every map change
	// right now its 30 x 90

	/**
	 * 
	 * @param surface 
	 * @param from_image image with level layout
	 * @return arrayList of sprites in the level
	 */
	public static ArrayList<Sprite> loadLevel(PApplet surface, String from_image) {

		System.out.print("Loading level...");

		try {
			BufferedImage map = ImageIO.read(new File(GameImage.getImagePathOutsideImgFolder(from_image)));

			System.out.println("Got image...");

			double scalingY = actualMapHeight / map.getHeight();
			double scalingX = actualMapWidth / map.getWidth();

			for (int y = 0; y < map.getHeight(); y++) {

				int startX = 0;
				int previousColor = -1;

				for (int x = 0; x <= map.getWidth(); x++) {

					/// System.out.println("Reading pixel...");

					int currentColor = -2; // nothing

					if (x == map.getWidth()) {
						currentColor = -1;
						continue;

					} else {
						currentColor = map.getRGB(x, y) & 0xFFFFFF;
					}

					if (currentColor != previousColor) { // last block set ended

						if (previousColor != 0x000064) {

							double px = startX * scalingX;
							double py = y * scalingY;

							if (previousColor == 0xFFC26B) {

								int segments = (x - startX) - 1; // 0 still has start and end

								obstacles.add(new Block(surface, "sponge", px, py, segments, BLOCKS_HEIGHT));

							} else if (previousColor == 0x8686FF) {

								// System.out.printf("Pixel at (%d,%d) = 0x%06X%n", x, y, previousColor);

								obstacles.add(new Crate(surface, px, py, 1, BLOCKS_HEIGHT, 0, 2, 20));

							} else if (previousColor == 0xE26BFF) {
								// the demo color I believe?
								// the robotically moving sponge

								/*
								 * obstacles.add(0, new MovingBlock(surface, "bubble", px, py, 1, 50, 1, -2,
								 * 50));
								 * 
								 */

							} else if (previousColor == 0x6BE5F2) {

								obstacles.add(0, new Jellyfish(surface, "jelly", px, py, 1, 100, 0, 0, 100, 400));
							} else if (previousColor == 0xC8F6D3) {
								obstacles.add(0,
										new Jellyfish(surface, "jelly-green", px, py, 1, 75, 0, 0, 100, 400));

							} else if (previousColor == 0xff3c00) {
								obstacles.add(0,
										new Jellyfish(surface, "jelly-pink", px, py, 1, 200, 0, 0, 500, 500));

							} else if (previousColor == 0xD2D2D2) {
								obstacles.add(0,
										new Jellyfish(surface, "jelly-comb", px, py, 1, 100, 0, 0, 100, 400));

							} else if (previousColor == 0xDB6BF2) {
								obstacles.add(0, new Fish(surface, "fish", px, py, 1, 50, 0, 0, 300, 170));
							} else if (previousColor == 0x006b85) {
								
								obstacles.add(0, new BubbleSpawner(surface, px, py + 30, 1, 10));
								obstacles.add(new Block(surface, "bubsign.png", px + 50, py - 140, 300, 150));
								
							} else if (previousColor == 0xffffff) {
								obstacles.add(new Block(surface, "spacerock.png", px, py, 50, 50));
								
							} else if (previousColor == 0xb9b9ff) {
								obstacles.add(new UFO(surface, px, py, 0, 100, 1, 2, 50));
							} else if (previousColor == 0xdfa0ba) {
								obstacles.add(new Block(surface, "spacerock.png", px, py, 100, 100));
							} else if (previousColor == 0xbc5cd6) {
								obstacles.add(new Block(surface, "star.png", px, py, 50, 50));
							}

						}

						// when run finished
						startX = x;
						previousColor = currentColor;

					}
					

				}

			}

			obstacles.add(new Bubble(surface, 600, 3600 + 3300, 1, BLOCKS_HEIGHT));
			
			obstacles.add(new Chest(surface,  1000, 3600 + 3400, 1, 130));
			obstacles.add(new Block(surface, "sign.png", 850, 3600 + 3281, 1, 130));
			obstacles.add(new Instruc(surface,  250, 3600 + 3401, 1, 130));

		} catch (IOException e) {
			System.err.println("Failed to load level: " + e.getMessage());
		}

		// System.out.println(obstacles);
		return obstacles;
	}
}
