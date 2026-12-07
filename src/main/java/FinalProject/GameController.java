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
	}
	
	/**
	 * Method for event handling player clicks
	 * @return void
	 */
	public void handleTileClick() {}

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
}
