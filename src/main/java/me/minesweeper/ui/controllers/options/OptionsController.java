package me.minesweeper.ui.controllers.options;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import me.minesweeper.utils.Utils;
import me.minesweeper.utils.Assets;

import java.io.IOException;

public class OptionsController {

	@FXML
	private ToggleGroup difficulty;
	@FXML
	private Label lblSize;
	@FXML
	private Label lblMineCount;

	private String gameDifficulty = Assets.EASY_BOARD;

	@FXML
	private void changeDifficulty(ActionEvent event) {
		RadioButton source = (RadioButton) event.getSource();
		if(source.equals(difficulty.getToggles().get(0))) {
			lblSize.setText("11 x 11");
			lblMineCount.setText("13");
			gameDifficulty = Assets.EASY_BOARD;
			return;
		}
		if(source.equals(difficulty.getToggles().get(1))) {
			lblSize.setText("25 x 15");
			lblMineCount.setText("50");
			gameDifficulty = Assets.MEDIUM_BOARD;
			return;
		}
		lblSize.setText("50 x 30");
		lblMineCount.setText("200");
		gameDifficulty = Assets.HARD_BOARD;
	}

	@FXML
	private void exit() {
		Platform.exit();
	}

	@FXML
	private void start() throws IOException {
		if(difficulty.getSelectedToggle() == null) {
			return;
		}
		Utils.optionsStage.hide();
		Utils.switchScenes(Utils.boardStage, gameDifficulty);
		Utils.boardStage.show();
	}

}
