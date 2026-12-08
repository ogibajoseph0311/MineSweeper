package FinalProject;

import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;

public class GameController {
	
	//fields
	private GameBoard gameBoard;
	private GridPane gridPane;
	private Label timerLabel;
	private Label mineCountLabel;
	private TileView[][] tileView;

	public GameController(GameBoard gameBoard) {
		this.gameBoard = gameBoard;
		gridPane = new GridPane();
		int rows = gameBoard.getRows();
		int cols = gameBoard.getCols();
		tileView = new TileView[rows][cols];
		for(int r = 0; r < rows; r++) {
			for(int c = 0; c < cols; c++) {
				tileView[r][c] = new TileView(r, c);
				gridPane.getChildren().add(tileView[r][c]);
			}
		}
	}
	
	/**
	 * Method for event handling player clicks
	 * @return void
	 */
	public void handleTileClick(int row, int col) {
		gameBoard.revealTile(row, col);
	}

	/**
	 * Method for updating the GUI
	 * @return void
	 */
	public void updateView() {}

	/**
	 * Method for resetting game
	 * @return void
	 */
	public void reset() {}

	public GridPane getGridPane() {
		return this.gridPane;
	}
}
