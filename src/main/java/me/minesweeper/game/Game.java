package me.minesweeper.game;

import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;
import me.minesweeper.utils.Assets;
import me.minesweeper.utils.Utils;

import java.util.*;

public class Game {

	ArrayList<ImageView> imageViews;
	ArrayList<Field> board;
	Label lblTime;
	Label lblMines;

	Timer timer;
	Generator generator;

	int width;
	int height;
	int mineCount;

	Time time;
	boolean running;
	public boolean first;
	int minesLeft;
	ArrayList<Integer> duplicateFlow;

	public Game(ArrayList<ImageView> imageViews, int difficulty, Label lblTime, Label lblMines) {
		this.imageViews = imageViews;
		this.lblTime = lblTime;
		this.lblMines = lblMines;

		time = new Time();
		init(difficulty);
	}

	private void init(int difficulty) {
		switch(difficulty) {
			case 0 -> {
				width = 11;
				height = 11;
				mineCount = 13;
			}
			case 1 -> {
				width = 25;
				height = 15;
				mineCount = 50;
			}
			case 2 -> {
				width = 50;
				height = 30;
				mineCount = 200;
			}
		}
		running = false;
		first = true;
		minesLeft = mineCount;
		board = Utils.createBoard(imageViews);
		generator = new Generator(imageViews, board, mineCount, width, height);
	}

	public void click(MouseEvent event) {
		ImageView source = (ImageView) event.getSource();
		int index = imageViews.indexOf(source);
		if(first) {
			first = false;
			running = true;
			newGame();
			generator.generate(index);
			startTimer();
		}
		if(!running) {
			return;
		}
		if(event.getButton().equals(MouseButton.PRIMARY)) {
			open(index);
			duplicateFlow = new ArrayList<>();
			openAdjacent(index, "o");
			duplicateFlow = null;
		} else if(event.getButton().equals(MouseButton.SECONDARY)) {
			flag(index);
		}
		if(minesLeft == 0) {
			for(int i = 0; i < mineCount; i++) {
				if(!board.get(i).flagged && board.get(i).number == -1) {
					postGame(false);
					return;
				}
			}
			postGame(true);
		}
	}

	private void open(int index) {
		Field selected = board.get(index);
		if(selected.number == -1) {
			postGame(false);
			return;
		}
		selected.open();
		updateBoard();
	}

	private void openAdjacent(int index, String tagsString) {
		if(board.get(index).number != 0) {
			return;
		}
		ArrayList<String> tags = new ArrayList<>();
		Collections.addAll(tags, tagsString.split(" "));
		int x = index % width;
		int y = index / height;
		duplicateFlow.add(index);
		if(Utils.checkBounds(x + 1, y, width, height)) {
			if(board.get(y * height + (x + 1)).number == 0) {
				open(y * height + (x + 1));
				openAdjacentNumber(index);
				if((tags.contains("r") || tags.contains("o")) && !Utils.duplicate(duplicateFlow, y * height + (x + 1))) {
					openAdjacent(y * height + (x + 1), "r u d");
				}
			}
		}
		if(Utils.checkBounds(x - 1, y, width, height)) {
			if(board.get(y * height + (x - 1)).number == 0) {
				open(y * height + x - 1);
				openAdjacentNumber(index);
				if((tags.contains("l") || tags.contains("o")) && !Utils.duplicate(duplicateFlow, y * height + (x - 1))) {
					openAdjacent(y * height + x - 1, "l u d");
				}
			}
		}
		if(Utils.checkBounds(x, y + 1, width, height)) {
			if(board.get((y + 1) * height + x).number == 0) {
				open((y + 1) * height + x);
				openAdjacentNumber(index);
				if((tags.contains("d") || tags.contains("o")) && !Utils.duplicate(duplicateFlow, (y + 1) * height + x)) {
					openAdjacent((y + 1) * height + x, "d l r");
				}
			}
		}
		if(Utils.checkBounds(x, y - 1, width, height)) {
			if(board.get((y - 1) * height + x).number == 0) {
				open((y - 1) * height + x);
				openAdjacentNumber(index);
				if((tags.contains("u") || tags.contains("o")) && !Utils.duplicate(duplicateFlow, (y - 1) * height + x)) {
					openAdjacent((y - 1) * height + x, "u l r");
				}
			}
		}
	}

	private void openAdjacentNumber(int index) {
		int x = index % width;
		int y = index / height;
		if(Utils.checkBounds(x + 1, y, width, height)) open(y * height + (x + 1));
		if(Utils.checkBounds(x - 1, y, width, height)) open(y * height + (x - 1));
		if(Utils.checkBounds(x, y + 1, width, height)) open((y + 1) * height + x);
		if(Utils.checkBounds(x, y - 1, width, height)) open((y - 1) * height + x);
		if(Utils.checkBounds(x + 1, y + 1, width, height)) open((y + 1) * height + (x + 1));
		if(Utils.checkBounds(x + 1, y - 1, width, height)) open((y - 1) * height + (x + 1));
		if(Utils.checkBounds(x - 1, y + 1, width, height)) open((y + 1) * height + (x - 1));
		if(Utils.checkBounds(x - 1, y - 1, width, height)) open((y - 1) * height + (x - 1));
	}

	private void flag(int index) {
		Field selected = board.get(index);
		selected.flag();
		minesLeft += selected.flagged ? -1 : 1;
		updateBoard();
	}

	public void newGame() {
		stopTimer();
		board.replaceAll(ignored -> new Field());
		closeAll();
		time.setElapsedTime(0);
		minesLeft = mineCount;
		lblTime.setText("00:00:00");
	}

	private void postGame(boolean win) {
		running = false;
		openAll();
		stopTimer();
		String timeString = String.format("%02d:%02d:%02d", time.getElapsedTime() / 60000, time.getElapsedTime() / 1000, time.getElapsedTime() / 10 % 100);
		Alert alert;
		if(win) {
			alert = Utils.createInfoAlert("End of game", "You won!", "Time: " + timeString, Alert.AlertType.INFORMATION);
		} else {
			alert = Utils.createInfoAlert("End of game", "You lost :(", "Time: " + timeString + " Mines Left: " + minesLeft, Alert.AlertType.INFORMATION);
		}
		alert.showAndWait();
	}

	public void back() {
		stopTimer();
		Alert alert = Utils.createInfoAlert("Confirm exit", "Back to difficulty Selection",
				"Are you sure you want to go back, this game will be lost", Alert.AlertType.CONFIRMATION);
		Optional<ButtonType> result = alert.showAndWait();
		if(result.get().equals(ButtonType.OK)) {
			Utils.boardStage.close();
			Utils.optionsStage.show();
			return;
		}
		startTimer();
	}

	public void startTimer() {
		if(!running) {
			return;
		}
		timer = new Timer(true);
		timer.schedule(Utils.createTask(time, lblTime), 0, 10);
	}

	private void stopTimer() {
		if(timer != null) {
			timer.cancel();
		}
		timer = new Timer(true);
	}

	private void openAll() {
		for(Field field : board) {
			field.open = true;
		}
		updateBoard();
	}
	private void closeAll() {
		for(Field field : board) {
			field.open = false;
		}
		updateBoard();
	}
	private void updateBoard() {
		for(int i = 0; i < board.size(); i++) {
			updateBoard(i);
		}
	}
	private void updateBoard(int i) {
		lblMines.setText(String.valueOf(minesLeft));
		Field selected = board.get(i);
		if(selected.open) {
			switch(selected.number) {
				case -1 -> imageViews.get(i).setImage(Assets.MINE);
				case 0 -> imageViews.get(i).setImage(Assets.NO_MINE);
				case 1 -> imageViews.get(i).setImage(Assets.ONE);
				case 2 -> imageViews.get(i).setImage(Assets.TWO);
				case 3 -> imageViews.get(i).setImage(Assets.THREE);
				case 4 -> imageViews.get(i).setImage(Assets.FOUR);
				case 5 -> imageViews.get(i).setImage(Assets.FIVE);
				case 6 -> imageViews.get(i).setImage(Assets.SIX);
				case 7 -> imageViews.get(i).setImage(Assets.SEVEN);
				case 8 -> imageViews.get(i).setImage(Assets.EIGHT);
			}
			return;
		}
		if(selected.flagged) {
			imageViews.get(i).setImage(Assets.FLAGGED_BLOCK);
			return;
		}
		imageViews.get(i).setImage(Assets.UNOPENED_BLOCK);
	}

}
