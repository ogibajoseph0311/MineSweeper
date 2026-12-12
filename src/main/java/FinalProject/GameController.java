package FinalProject;

import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.animation.AnimationTimer;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.Priority;
import javafx.scene.Node;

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
	private AnimationTimer timer;
	private boolean firstClick = true;
	private long lastDisplayedSecond;

	//Default constructor, takes a gameboard parameter to tie it to game logic
	public GameController(GameBoard gameBoard) {
		this.gameBoard = gameBoard;
		this.stackPane = new StackPane();
		this.gridPane = new GridPane();
		this.endPane = new Pane();
		this.timerLabel = new Label();
		int rows = gameBoard.getRows();
		int cols = gameBoard.getCols();
		this.tileView = new TileView[rows][cols];

		//TileView layout constraints:
		for(int r = 0; r < rows; r++) {
			RowConstraints rc = new RowConstraints();
			rc.setPercentHeight(100.0 / rows);
			rc.setVgrow(Priority.ALWAYS);
			this.gridPane.getRowConstraints().add(rc);
		}
		for(int c = 0; c < cols; c++) {
			ColumnConstraints cc = new ColumnConstraints();
			cc.setPercentWidth(100.0 / cols);
			cc.setHgrow(Priority.ALWAYS);
			this.gridPane.getColumnConstraints().add(cc);
		}

		//Creation of TileView grid
		for(int r = 0; r < rows; r++) {
			for(int c = 0; c < cols; c++) {
				this.tileView[r][c] = new TileView(r, c);
				this.tileView[r][c].setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

				final int row = r;
				final int col = c;
				this.tileView[r][c].setOnMouseClicked(this::handleTileClick);
				this.gridPane.add(tileView[r][c], c, r);
			}
		}

		this.endPane.getChildren().add(timerLabel);
		this.stackPane.getChildren().addAll(endPane, gridPane);
	}
	
	/**
	 * Method for event handling player clicks
	 * @return void
	 */
	public void handleTileClick(MouseEvent e) {
		//check to see if game is over to prevent further actions after such
		if(this.gameBoard.getGameOver()) { return; }

		//start timer on first click
		if(this.firstClick) {
			this.firstClick = false;
			this.startTime = 0;
			startTimer();
		}

		Node clickedNode = (Node) (e.getSource());
		Integer r = GridPane.getRowIndex(clickedNode);
		Integer c = GridPane.getColumnIndex(clickedNode);

		int row = (r == null) ? 0 : r;
		int col = (c == null) ? 0 : c;

		if(e.getButton() == MouseButton.PRIMARY) {
			this.gameBoard.revealTile(row, col);
			if(this.gameBoard.getGameOver()) {
				setGameOver(true);
			}
		}

		if(e.getButton() == MouseButton.SECONDARY) { this.gameBoard.placeFlag(row, col); }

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
		gameOverLabel = new Label();
		if(gameBoard.validateWin()) {
			this.gameOverLabel.setText("Game Over! You Won!");
		} else {
			this.gameOverLabel.setText("Game Over! You Lost!");
		}

		this.endPane.getChildren().add(gameOverLabel);
	}

	/**
	 * Method for updating the GUI, tileView by tileView
	 * @return void
	 */
	public void updateView() {
		for(int r = 0; r < this.gameBoard.getRows(); r++) {
			for(int c = 0; c < this.gameBoard.getCols(); c++) {
				Tile tile = this.gameBoard.getTile(r, c);
				this.tileView[r][c].render(tile);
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
		this.lastDisplayedSecond = -1;
		this.timer = new AnimationTimer() {
			@Override
			public void handle(long now) {
				if(startTime == 0) { startTime = now; }
				long elapsedSeconds = (now - startTime) / 1_000_000_000L;

				if(elapsedSeconds != lastDisplayedSecond) {
					lastDisplayedSecond = elapsedSeconds;
					timerLabel.setText(String.format("%03d", elapsedSeconds));
				}
			}
		};
		this.timer.start();
	}
}
