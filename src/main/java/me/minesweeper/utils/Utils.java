package me.minesweeper.utils;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import me.minesweeper.game.Field;
import me.minesweeper.game.Time;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.TimerTask;

public class Utils {

	public static Stage optionsStage;
	public static Stage boardStage;

	private Utils() {}

	public static void switchScenes(Stage stage, String scene) throws IOException {
		stage.setScene(new Scene(FXMLLoader.load(Utils.class.getResource(scene))));
	}

	public static boolean checkBounds(int x, int y, int width, int height) {
		return x >= 0 && y >= 0 && x < width && y < height;
	}

	public static boolean duplicate(ArrayList<Integer> list, int element) {
		for(int temp : list) {
			if(temp == element) {
				return true;
			}
		}
		return false;
	}

	public static TimerTask createTask(Time time, Label label) {
		return new TimerTask() {
			@Override
			public void run() {
				time.addToTime(10);
				updateTimer(time, label);
			}
		};
	}

	public static void updateTimer(Time time, Label label) {
		int ms = time.getElapsedTime() / 10 % 100;
		int s = time.getElapsedTime() / 1000 % 60;
		int m = time.getElapsedTime() / 60000;
		Platform.runLater(() -> label.setText(String.format("%02d:%02d:%02d", m, s, ms)));
	}

	public static ArrayList<Field> createBoard(ArrayList<ImageView> imageViews) {
		ArrayList<Field> board = new ArrayList<>();
		for(int i = 0; i < imageViews.size(); i++) {
			board.add(new Field());
		}
		return board;
	}

	public static Alert createInfoAlert(String title, String header, String text, Alert.AlertType type) {
		Alert alert = new Alert(type);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(text);
		return alert;
	}

}
