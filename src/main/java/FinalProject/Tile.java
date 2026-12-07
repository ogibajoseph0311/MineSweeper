package FinalProject;

public class Tile {
	
	//fields
	private int row;
	private int col;
	private boolean hasMine;
	private boolean revealed;
	private int adjacentMines;
	private boolean flagged;

	//Default Constructor
	public Tile(int row, int col) {
		this.row = row;
		this.col = col;
	}

	/**
	 * Method for returning value of revealed field
	 * @return boolean
	 */
	public boolean isRevealed() {
		return this.revealed;
	}
	
	/**
	 * Method for revealing a tile on GameBoard
	 * @return void
	 */
	public void setRevealed(boolean b) {
		this.revealed = b;
	}

	/**
	 * Method for returning value of flagged variable
	 * @return boolean
	 */
	public boolean isFlagged() {
		return this.flagged;
	}

	/**
	 * Method for toggling whether or not Tile has a flag
	 * @return void
	 */
	public void setFlag(boolean b) {
		this.flagged = b;
	}

	/**
	 * Method for getting Row number
	 * @return int
	 */
	public int getRow() {
		return this.row;
	}

	/**
	 * Method for getting column number
	 * @return int
	 */
	public int getCol() {
		return this.col;
	}

	/**
	 * Method for setting row number
	 * @return void
	 */
	public void setRow(int row) {
		this.row = row;
	}

	/**
	 * Method for setting column number
	 * @return void
	 */
	public void setCol(int col) {
		this.col = col;
	}

	/**
	 * Method for checking hasMine
	 * @return boolean
	 */
	public boolean isHasMine() {
		return this.hasMine;
	}

	/**
	 * Method to set hasMine value
	 * @return void
	 */
	public void setHasMine(boolean b) {
		this.hasMine = b;
	}

	/**
	 * Method for returning count of adjacent mines
	 * @return int
	 */
	public int getAdjacentMines() {
		return this.adjacentMines;
	}

	/**
	 * Method for setting count of adjacent mines
	 * @return void
	 */
	public void setAdjacentMines(int adjacentMines) {
		this.adjacentMines = adjacentMines;
	}
}
