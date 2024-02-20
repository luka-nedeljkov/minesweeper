package me.minesweeper.utils;

import javafx.scene.image.Image;

public class Assets {

	public static final String OPTIONS = "/me/minesweeper/ui/fxml/options/Options.fxml";
	public static final String EASY_BOARD = "/me/minesweeper/ui/fxml/boards/EasyBoard.fxml";
	public static final String MEDIUM_BOARD = "/me/minesweeper/ui/fxml/boards/MediumBoard.fxml";
	public static final String HARD_BOARD = "/me/minesweeper/ui/fxml/boards/HardBoard.fxml";

	public static final Image UNOPENED_BLOCK = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/unopened_block.png"));
	public static final Image FLAGGED_BLOCK = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/flagged_block.png"));
	public static final Image NO_MINE = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/no_mine.png"));
	public static final Image MINE = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/mine.png"));
	public static final Image ONE = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/1_mine.png"));
	public static final Image TWO = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/2_mines.png"));
	public static final Image THREE = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/3_mines.png"));
	public static final Image FOUR = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/4_mines.png"));
	public static final Image FIVE = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/5_mines.png"));
	public static final Image SIX = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/6_mines.png"));
	public static final Image SEVEN = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/7_mines.png"));
	public static final Image EIGHT = new Image(Assets.class.getResourceAsStream("/me/minesweeper/images/8_mines.png"));

}
