package core;

import processing.core.*;
import java.nio.file.Paths;
import java.io.File;

/**
 * Displays an animation
 * @author Leshui Feng
 * 
 */
public class Animation {
    private PImage[] frames;
    private int currentFrame;
    private int totalFrames;
    
    private int fps;
    private long lastUpdate;
    
    private PApplet surface;
    /**
     * Constructs an Animation object that loads and manages a sequence of frames
     * 
     * @param surface the PApplet surface for drawing the frames
     * @param folder the folder name containing the animation frames
     * @param totalFrames the total number of frames in the animation
     * @param fps the frames per second speed at which the animation should play
     */
    public Animation(PApplet surface, String folder, int totalFrames, int fps) {
    	// must use a naming convention btw
    	
        this.surface = surface;
        this.fps = fps;
        this.totalFrames = totalFrames;
        this.frames = new PImage[totalFrames];

        for (int i = 0; i < totalFrames; i++) {
        	
        	String reut = System.getProperty("user.dir");
        	String path = Paths.get(reut, "frames", "starting", "frame" + (i+1) + ".png").toString();

        
        	frames[i] = surface.loadImage(path);
        	if (frames[i] == null) {
        	    System.err.println("Errors" + path);
        	}

        }

        this.currentFrame = 0;
        this.lastUpdate = System.currentTimeMillis();
    }

    private void update() {
        long now = System.currentTimeMillis();
        // telling program to wait
        
        if (now - lastUpdate > 1000 / fps) {
            currentFrame = (currentFrame + 1) % totalFrames; 
            
            lastUpdate = now;
        }
    }

    public void draw(float x, float y, float width, float height) {
    	update();
        surface.image(frames[currentFrame], x, y, width, height);
    }
}
