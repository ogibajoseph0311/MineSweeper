package FinalProject;

import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.scene.input.MouseButton;

public class GameController {
	
	//fields
	private GameBoard gameBoard;
	private StackPane stackPane;
	private GridPane gridPane;
	private Pane endPane;
	private Label timerLabel;
	private Label gameOverLabel;
	private TileView[][] tileView;
	private long startTime = 0;
	private long elapsedToEnd;
	private AnimationTimer timer;
	private boolean firstClick = true;

	//Default constructor, takes a gameboard parameter to tie it to game logic
	public GameController(GameBoard gameBoard) {
		this.gameBoard = gameBoard;
		this.stackPane = new StackPane();
		this.gridPane = new GridPane();
		this.endPane = new Pane();
		int rows = gameBoard.getRows();
		int cols = gameBoard.getCols();
		this.tileView = new TileView[rows][cols];
		for(int r = 0; r < rows; r++) {
			for(int c = 0; c < cols; c++) {
				this.tileView[r][c] = new TileView(r, c);
				this.tileView[r][c].prefWidthProperty().bind(this.gridPane.widthProperty().divide(cols));
				this.tileView[r][c].prefHeightProperty().bind(this.gridPane.heightProperty().divide(rows));

				final int row = r;
				final int col = c;
				this.tileView[r][c].setOnMouseClicked(e -> {
					if(e.getButton() == MouseButton.PRIMARY) { handleTileClick(row, col); }
					if(e.getButton() == MouseButton.SECONDARY) { handleTileClick(row, col); }
				});
				this.gridPane.add(tileView[r][c], c, r);
			}
		}

		this.stackPane.getChildren().add(gridPane);
	}
	
	/**
	 * Method for event handling player clicks
	 * @return void
	 */
	public void handleTileClick(int row, int col) {
		//check to see if game is over to prevent further actions after such
		if(gameBoard.getGameOver()) { return; }

		//start timer on first click
		if(firstClick) {
			firstClick = false;
			startTime = 0;
			timer.start();
		}

		updateView();	//continue with tile rendering logic
	}

	/**
	 * Method to set game over value of gameBoard, and update display
	 * @return void
	 */
	public void setGameOver(boolean gameOver) {
		gameBoard.setGameOver(gameOver);
		if(timer != null) { timer.stop(); }	//ensure timer is stopped when gameOver is true

		//Display logic for win or loss
		if(gameBoard.validateWin()) {
			this.gameOverLabel.setText("Game Over! You Won!");
		} else {
			this.gameOverLabel.setText("Game Over! You Lost!");
		}

		this.stackPane.getChildren().add(this.endPane);
	}

	/**
	 * Method for updating the GUI, tileView by tileView
	 * @return void
	 */
	public void updateView() {
		for(int r = 0; r < gameBoard.getRows(); r++) {
			for(int c = 0; c < gameBoard.getCols(); c++) {
				Tile tile = gameBoard.getTile(r, c);
				tileView[r][c].render(tile);
			}
		}
	}

	/**
	 * Method for resetting game
	 * @return void
	 */
	public void reset() {
		if(this.timer != null) { this.timer.stop(); }
		gameBoard.setGameOver(false);
		this.firstClick = true;
		this.startTime = 0;
		this.timerLabel.setText("0");

		updateView();
	}

	public GridPane getGridPane() {
		return this.gridPane;
	}

	public void startTimer() {
		this.timerLabel = new Label("0s");
		this.timer = new AnimationTimer() {
			@Override
			public void handle(long now) {
				if(startTime == 0) { startTime = now; }
				long totalNanos = elapsedToEnd + (now - startTime);
				double seconds = totalNanos / 1_000_000_000.0;

				timerLabel.setText(String.format("%.2f s", seconds));
			}
		};
	}
}
