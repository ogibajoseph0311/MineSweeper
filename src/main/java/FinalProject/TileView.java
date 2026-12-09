package FinalProject;

import javafx.scene.image.*;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TileView extends StackPane {
	
	//fields
	private Rectangle background;
	private int adjacentMines;
	private int row;
	private int col;
	private Text text;
	private Color[] numberColors = new Color[]{
		Color.BLUE,
		Color.GREEN,
		Color.RED,
		Color.DARKBLUE,
		Color.DARKRED,
		Color.TEAL,
		Color.BLACK,
		Color.GRAY
	};

	//Default constructor, takes row and col params to store as fields, sets style and creates ImageView
	public TileView(int row, int col) {
		this.row = row;
		this.col = col;
		background = new Rectangle();
		background.setStroke(Color.DARKGRAY);
		text = new Text();
		text.setFont(Font.font("Cantrell", FontWeight.BOLD, 14));

		getChildren().addAll(background, text);
	}
	
	/**
	 * Method for rendering tile to GUI
	 * @return void
	 */
	public void render(Tile tile) {
		//If tile is not revealed:
		if(!tile.isRevealed()) {
			background.setFill(Color.LIGHTGRAY);
			if(tile.isFlagged()) {
				text.setText("flag");
				text.setFill(Color.RED);
			} else {
				text.setText("");
			}
		}

		//If tile is revealed and has a mine:
		if(tile.isHasMine()) {
			background.setFill(Color.TOMATO);
			text.setText("bomb");
			text.setFill(Color.BLACK);
			return;
		}

		//If tile is revealed and no mine:
		background.setFill(Color.WHITESMOKE);
		int count = tile.getAdjacentMines();
		if(count > 0 ) {
			text.setText(String.valueOf(count));
			text.setFill(numberColors[count]);	//pull color for numbering based on count of mines, stored in an array
		} else {
			text.setText("");	//blank for no adjacent mines
		}
	}

	/**
	 * Method for GameController to be able to easily assign number of adjacent mines to each tileview
	 * @return void
	 */
	public void setAdjacentMines(int adjacentMines) {
		this.adjacentMines = adjacentMines;
	}

	/**
	 * Getter method for row field
	 * @return int
	 */
	public int getRow() { return this.row; }

	/**
	 * Getter method for col field
	 * @return int
	 */
	public int getCol() { return this.col; }

}
