package FinalProject;

public class GameBoard {
	
	//Fields
	private final int ROWS = 9;
	private final int COLS = 9;
	private final int TOTAL_TILES = ROWS * COLS;
	private final int MINE_COUNT = 10;	//constant MINE_COUNT for set number of mines placed on the gameboard
	private Tile[][] grid = new Tile[this.ROWS][this.COLS];	//board is generated using Tile objects from Tile.java
	private boolean gameOver;
	private int flagsPlaced;
	private boolean minesPlaced;

	//Default constructor initializes the board. Mines are placed on the first reveal
	//so the first click is guaranteed to be safe.
	public GameBoard() {
		initializeBoard();
	}
	
	/**
	 * Initializes Game Board
	 * @return void
	 */
	public void initializeBoard() {
		this.minesPlaced = false;
		//loop through grid array to initialize each Tile, so we can access its own functionality for easier management
		for(int r = 0; r < this.ROWS; r++) {
			for(int c = 0; c < this.COLS; c++) {
				this.grid[r][c] = new Tile(r, c);
			}
		}
	}

	/**
	 * Places mines in gameboard utilizing random numbers as row and col values.
	 * The 3x3 area around the first clicked tile is left clear so the first click
	 * always opens a safe region.
	 * @author OpenCode
	 * @return void
	 */
	public void placeMines(int safeRow, int safeCol) {
		int placed = 0;
		while(placed < MINE_COUNT) {
			int r = (int) (Math.random() * ROWS);
			int c = (int) (Math.random() * COLS);

			//Do not place a mine in the first-clicked tile or any of its neighbors
			if(Math.abs(r - safeRow) <= 1 && Math.abs(c - safeCol) <= 1) {
				continue;
			}
			//Do not place more than one mine on the same tile
			if(grid[r][c].isHasMine()) {
				continue;
			}

			grid[r][c].setHasMine(true);
			placed++;
		}
	}

	/**
	 * Places mines and calculates adjacent mine counts once, before the first reveal.
	 * @author OpenCode
	 * @return void
	 */
	private void ensureMinesPlaced(int safeRow, int safeCol) {
		if(this.minesPlaced) { return; }

		placeMines(safeRow, safeCol);
		setCountAdjacentMines();
		this.minesPlaced = true;
	}

	/**
	 * Method for revealing tile when player clicks a tile
	 * @return void
	 */
	public void revealTile(int row, int col) {
		//Checks for bounds before touching the grid
		if(!isValid(row, col)) {
			return;
		}

		//Checks for revealed status and flagged status
		if(grid[row][col].isRevealed() || grid[row][col].isFlagged()) {
			return;
		}

		//Place mines around the first successfully revealed tile so it cannot be a mine
		ensureMinesPlaced(row, col);

		//gameOver if mine
		if(grid[row][col].isHasMine()) {
			this.gameOver = true;
			return;
		}
		grid[row][col].setRevealed(true);	//If the above are not true

		//if adjacentMines is not zero, do not reveal any other tiles
		if(grid[row][col].getAdjacentMines() > 0) {
			return;
		}

		//Now for the iterations to reveal all adjacent empty tiles
		for(int r = -1; r < 2; r++) {
			for(int c = -1; c < 2; c++) {
				if(r == 0 && c == 0) {	//This specifies current tile
					continue;
				}
				revealTile(row + r, col + c);
			}
		}
	}

	/**
	 * Method for checking if a tile is within bounds to avoid ArrayIndexOutOfBoundsException
	 * @return boolean
	 */
	public boolean isValid(int row, int col) {
		return row >= 0 && row < ROWS && col >=0 && col < COLS;
	}

	/**
	 * Method for placing a flag when user left-clicks a tile
	 * @return void
	 */
	public void placeFlag(int row, int col) {
		//check if flag is already there or not
		if(this.grid[row][col].isFlagged()) {
			this.grid[row][col].setFlag(false);
			this.flagsPlaced--;
		} else {
			//takes parameters to specify tile, sets tile's own flagged field as true, and updates flagsPlaced
			this.grid[row][col].setFlag(true);
			this.flagsPlaced++;

		}
	}

	/**
	 * Method for couting adjacent mines for displaying number for player
	 * @return void
	 */
	public void countAdjacentMines(int row, int col) {
		//set a counter, iterate through each grid IVO the tile specified in the parameters. count++ if isHasMine is true.
		int count = 0;
		for(int i = -1; i < 2; i++) {
			for (int j = -1; j < 2; j++) {
				if(i == 0 && j == 0) {
					continue;
				}
				if(isValid(row + i, col + j)) {
					if(grid[row + i][col + j].isHasMine()) {
						count++;
					}
				}
			}
		}
		//utilize the tile's own functionality to set count of surrounding mines in order to be used for generating visual number hints for player
		grid[row][col].setAdjacentMines(count);
	}

	/**
	 * Method for setting adjacentMines fields for all Tiles in GameBoard for simpler code
	 * @return void
	 */
	public void setCountAdjacentMines() {
		for(int r = 0; r < ROWS; r++) {
			for(int c = 0; c < COLS; c++) {
				countAdjacentMines(r, c);
			}
		}
	}

	/**
	 * Method for GameController to be able to access adjacentMines field of Tile via GameBoard
	 * @return int
	 */
	public int getAdjacentMines(int row, int col) {
		return grid[row][col].getAdjacentMines();
	}

	/**
	 * Method for checking if the player has won or not
	 * @return boolean
	 */
	public boolean validateWin() {
		int flaggedMines = 0;
		int revealedTiles = 0;

		//Count correctly flagged mines and revealed tiles without modifying board state
		for(int r = 0; r < ROWS; r++) {
			for(int c = 0; c < COLS; c++) {
				Tile tile = this.grid[r][c];
				if(tile.isHasMine() && tile.isFlagged()) {
					flaggedMines++;
				}
				if(tile.isRevealed()) {
					revealedTiles++;
				}
			}
		}

		//Win when every mine is flagged and every non-mine tile is revealed
		return flaggedMines == MINE_COUNT && revealedTiles == TOTAL_TILES - MINE_COUNT;
	}

	/**
	 * Method to return value of gameOver
	 * @return boolean
	 */
	public boolean getGameOver() {
		return this.gameOver;
	}

	/**
	 * Getter method for rows field
	 * @return int
	 */
	public int getRows() { return this.ROWS; }

	/**
	 * Getter method for cols field
	 * @return int
	 */
	public int getCols() { return this.COLS; }

	/**
	 * Method for returning Tile object to use for data retrieval
	 * @return Tile
	 */
	public Tile getTile(int row, int col) { return this.grid[row][col]; }

	/**
	 * Method for setting value of gameOver
	 * @return void
	 */
	public void setGameOver(boolean gameOver) { this.gameOver = gameOver; }

	/**
	 * Method for resetting gameBoard
	 * @return void
	 */
	public void reset() {
		//reset game logic and initialize new board
		this.gameOver = false;
		this.flagsPlaced = 0;
		initializeBoard();
	}
}
