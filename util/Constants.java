package util;

import java.awt.Color;

/**
 * Game-er shob fixed value ekhane thake.
 */
public final class Constants {
    private Constants() { }

    public static final int WINDOW_WIDTH = 720;
    public static final int GAME_HEIGHT = 440;

    public static final int HOLE_COLS = 3;
    public static final int HOLE_ROWS = 2;
    public static final int HOLE_COUNT = HOLE_COLS * HOLE_ROWS;

    public static final int POINTS_PER_HIT = 10;

    public static final Color SKY_TOP = new Color(120, 200, 255);
    public static final Color SKY_BOTTOM = new Color(215, 242, 255);
    public static final Color GRASS_TOP = new Color(120, 200, 80);
    public static final Color GRASS_BOTTOM = new Color(60, 150, 50);
    public static final Color DIRT_DARK = new Color(70, 40, 20);
    public static final Color DIRT_LIGHT = new Color(130, 85, 45);
    public static final Color MOLE_BODY = new Color(110, 80, 60);
}
