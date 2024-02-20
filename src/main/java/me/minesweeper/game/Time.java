package me.minesweeper.game;

public class Time {

	private int elapsedTime;

	public Time() {
		elapsedTime = 0;
	}

	public int getElapsedTime() {
		return elapsedTime;
	}

	public void setElapsedTime(int elapsedTime) {
		this.elapsedTime = elapsedTime;
	}

	public void addToTime(int time) {
		elapsedTime += time;
	}

	@Override
	public String toString() {
		return "Time{" +
				"elapsedTime=" + elapsedTime +
				'}';
	}

}
