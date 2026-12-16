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
	private Image flag;
	private ImageView flagView;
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
		this.background.widthProperty().bind(widthProperty());
		this.background.heightProperty().bind(heightProperty());
		// Keep the background out of the layout calculation. Its size is bound to
		// this StackPane's size, so leaving it managed makes its preferred size
		// feed back into the tile/grid layout and the grid grows every pulse.
		//OpenCode generated solution for endless sizing loop
		this.background.setManaged(false);
		background.setStroke(Color.DARKGRAY);
		text = new Text();
		text.setFont(Font.font("JetBrains Mono", FontWeight.BOLD, 14));

		getChildren().addAll(background, text);
	}
	
	/**
	 * Method for rendering tile to GUI
	 * @return void
	 */
	public void render(Tile tile) {
		//If tile is not revealed:
		if(!tile.isRevealed()) {
			this.background.setFill(Color.LIGHTGRAY);
			if(tile.isFlagged()) {
				//create new image only if flagged to prevent 
				//heavy resource utilization of doing it inside 
				//the constructor 
				this.flag = new Image(getClass().getResourceAsStream("/images/flag.png"));
				//now create the imageview to display it
				this.flagView = new ImageView(this.flag);

				//ensure image sizing and limits are appropriate
				//first, ensure ratio preservation
				this.flagView.setPreserveRatio(true);
				//now bind dimensions of flagView to container with a
				//multiplier to ensure it is not too large
				this.flagView.fitWidthProperty().bind(widthProperty().multiply(0.85));
				this.flagView.fitHeightProperty().bind(heightProperty().multiply(0.85));

				//ensure this new node does not register any clicks
				this.flagView.setMouseTransparent(true);

				//finally, ensure to add the imageview to children
				getChildren().add(this.flagView);
				// this.text.setText("flag");
				// this.text.setFill(Color.RED);
			} else {
				getChildren().remove(this.flagView);
			}
			return;
		}

		//If tile is revealed and has a mine:
		if(tile.isHasMine()) {
			this.background.setFill(Color.TOMATO);
			this.text.setText("bomb");
			this.text.setFill(Color.BLACK);
			return;
		}

		//If tile is revealed and no mine:
		this.background.setFill(Color.WHITESMOKE);
		int count = tile.getAdjacentMines();
		if(count > 0 ) {
			this.text.setText(String.valueOf(count));
			//pull color for numbering based on count of mines, stored in an array
			this.text.setFill(numberColors[count]);
		} else {
			this.text.setText("");	//blank for no adjacent mines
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
