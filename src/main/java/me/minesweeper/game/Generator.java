package me.minesweeper.game;

import javafx.scene.image.ImageView;
import me.minesweeper.utils.Utils;

import java.util.ArrayList;
import java.util.Random;

public class Generator {

	ArrayList<ImageView> imageViews;
	ArrayList<Field> mines;
	int mineCount;
	int width;
	int height;

	public Generator(ArrayList<ImageView> imageViews, ArrayList<Field> mines, int mineCount, int width, int height) {
		this.imageViews = imageViews;
		this.mines = mines;
		this.mineCount = mineCount;
		this.width = width;
		this.height = height;
	}

	public void generate(int index) {
		Random random = new Random();
		ArrayList<Integer> duplicates = new ArrayList<>();
		duplicates.add(index);
		int i = 0;
		while(i < mineCount) {
			int temp = random.nextInt(width * height);
			if(!Utils.duplicate(duplicates, temp)) {
				mines.get(temp).number = -1;
				duplicates.add(temp);
				i++;
			}
		}
		for(i = 0; i < mines.size(); i++) {
			int x = i % width;
			int y = i / height;
			if(Utils.checkBounds(x + 1, y, width, height)) mineProximity(x, y, x + 1, y);
			if(Utils.checkBounds(x - 1, y, width, height)) mineProximity(x, y, x - 1, y);
			if(Utils.checkBounds(x, y + 1, width, height)) mineProximity(x, y, x, y + 1);
			if(Utils.checkBounds(x, y - 1, width, height)) mineProximity(x, y, x, y - 1);
			if(Utils.checkBounds(x + 1, y + 1, width, height)) mineProximity(x, y, x + 1, y + 1);
			if(Utils.checkBounds(x + 1, y - 1, width, height)) mineProximity(x, y, x + 1, y - 1);
			if(Utils.checkBounds(x - 1, y + 1, width, height)) mineProximity(x, y, x - 1, y + 1);
			if(Utils.checkBounds(x - 1, y - 1, width, height)) mineProximity(x, y, x - 1, y - 1);
		}
	}

	private void mineProximity(int x, int y, int x1, int y1) {
		if(mines.get(y * height + x).number == -1) {
			return;
		}
		if(mines.get(y1 * height + x1).number == -1) {
			mines.get(y * height + x).number++;
		}
	}

}
