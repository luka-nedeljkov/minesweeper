module me.minesweeper {
	requires javafx.controls;
	requires javafx.fxml;


	opens me.minesweeper to javafx.fxml;
	exports me.minesweeper;
	exports me.minesweeper.ui.controllers.boards;
	opens me.minesweeper.ui.controllers.boards to javafx.fxml;
	exports me.minesweeper.ui.controllers.options;
	opens me.minesweeper.ui.controllers.options to javafx.fxml;
	exports me.minesweeper.game;
	opens me.minesweeper.game to javafx.fxml;
	exports me.minesweeper.utils;
	opens me.minesweeper.utils to javafx.fxml;
}