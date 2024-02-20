package me.minesweeper;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import me.minesweeper.utils.Utils;
import me.minesweeper.utils.Assets;

import java.io.IOException;

public class MinesweeperApplication extends Application {

	@Override
	public void start(Stage stage) throws IOException {
		FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(Assets.OPTIONS));
		Scene scene = new Scene(fxmlLoader.load());
		Utils.optionsStage = stage;
		Utils.boardStage = new Stage();
		Utils.boardStage.setTitle("Minesweeper");
		Utils.boardStage.setResizable(false);
		Utils.boardStage.getIcons().add(Assets.MINE);
		stage.setResizable(false);
		stage.setTitle("Select Difficulty");
		stage.setScene(scene);
		stage.getIcons().add(Assets.MINE);
		stage.show();
	}

	public static void main(String[] args) {
		launch();
	}

}