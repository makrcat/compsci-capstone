package screens;

/**
 *The screenSwitcher class is an interface that contains all
 * of different screens in the game represented by different numbers
 * @author Sunnie Gao 
 * 
 */
public interface ScreenSwitcher {
	public static final int STARTING_SCREEN = 0;
	public static final int GAME_SCREEN = 1;
	public static final int CREDITS_SCREEN = 2;
	public static final int END_SCREEN = 3;

	

	/**
	 * Switches between different screens
	 * 
	 * @param i represents the screen you want to switch to
	 */
	public void switchScreen(int i);
}
