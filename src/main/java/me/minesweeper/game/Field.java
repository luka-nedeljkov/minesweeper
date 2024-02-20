package me.minesweeper.game;

public class Field {

	int number;
	boolean open;
	boolean flagged;

	public Field() {
		number = 0;
		open = false;
		flagged = false;
	}

	@Override
	public String toString() {
		return "Field{" +
				"number=" + number +
				", open=" + open +
				", flagged=" + flagged +
				'}';
	}

	public void flag() {
		flagged = !flagged;
	}

	public void open() {
		if(flagged) {
			return;
		}
		open = true;
	}

}
