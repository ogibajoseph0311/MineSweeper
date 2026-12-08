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
	private Rectangle background;
	private Text adjacentMines;
	private ImageView flagIcon;
	private final Image IMAGE = new Image(getClass().getResourceAsStream("/images/flag.svg"));
	private BackgroundFill bgFill = new BackgroundFill(Color.GREY, new CornerRadii(0), new Insets(0));
	private int row;
	private int col;

	public TileView(int row, int col) {
		this.row = row;
		this.col = col;

		background = new Rectangle();
		flagIcon = new ImageView(IMAGE);

		background.setFill(Color.GREY);
		background.setStroke(Color.DARKSLATEGRAY);
		background.setStrokeWidth(2);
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
	public void setAdjacentMines(String text) {
		this.adjacentMines = new Text(text);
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
