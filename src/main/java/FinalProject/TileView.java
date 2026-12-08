package FinalProject;

import javafx.scene.shape.Rectangle;
import javafx.scene.image.*;
import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Background;
import javafx.scene.paint.Color;
import javafx.scene.layout.CornerRadii;
import javafx.geometry.Insets;

public class TileView extends Button {
	
	//fields
	private int adjacentMines;
	private ImageView flagIcon;
	private final Image IMAGE = new Image(getClass().getResourceAsStream("/images/flag.svg"));
	private int row;
	private int col;

	public TileView(int row, int col) {
		this.row = row;
		this.col = col;

		flagIcon = new ImageView(IMAGE);
		setStyle("-fx-background-color: #7D7D7D; -fx-border-color: #6D6D6D; -fx-border-width: 2px;");
	}
	
	/**
	 * Method for rendering tile to GUI
	 * @return void
	 */
	public void render(Tile tile) {}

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
