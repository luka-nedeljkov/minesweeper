package me.minesweeper.ui.controllers.boards;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import me.minesweeper.game.Game;
import me.minesweeper.utils.Assets;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class EasyBoardController implements Initializable {

	@FXML
	private GridPane grdBoard;
	@FXML
	private Label lblTime;
	@FXML
	private Label lblMines;

	private Game game;

	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {
		ArrayList<ImageView> imageViews = new ArrayList<>();
		for(int i = 0; i < grdBoard.getChildren().size(); i++) {
			ImageView temp = (ImageView) grdBoard.getChildren().get(i);
			temp.setImage(Assets.UNOPENED_BLOCK);
			imageViews.add(temp);
		}
		game = new Game(imageViews, 0, lblTime, lblMines);
	}

	@FXML
	private void click(MouseEvent event) {
		game.click(event);
	}

	@FXML
	private void newGame() {
		game.newGame();
		game.first = true;
	}

	@FXML
	private void back() {
		game.back();
	}

}
