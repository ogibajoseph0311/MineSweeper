package FinalProject;

public class GameBoard {
	
	//Fields
	private final int ROWS = 9;
	private final int COLS = 9;
	private final int MINE_COUNT = 10;	//constant MINE_COUNT for set number of mines placed on the gameboard
	private Tile[][] grid = new Tile[this.ROWS][this.COLS];	//board is generated using Tile objects from Tile.java
	private boolean gameOver;
	private int flagsPlaced;

	//Default Constructor implied
	
	/**
	 * Initializes Game Board
	 * @return void
	 */
	public void initalizeBoard() {
		for(int r = 0; r < this.ROWS; r++) {
			for(int c = 0; c < this.COLS; c++) {
				grid[r][c] = new Tile(r, c);
			}
		}
	}

	/**
	 * Places mines in gameboard utilizing random numbers as row and col values
	 * @return void
	 */
	public void placeMines() {
		for(int i = 0; i < MINE_COUNT; i++) {
			int r1 = (int) (Math.random() * 10);
			int r2 = (int) (Math.random() * 10);
			if(grid[r1][r2].isHasMine()) {
				continue;
			} else {
				grid[r1][r2].setHasMine(true);
			}
		}
	}

	/**
	 * Method for revealing tiles when player clicks a tile
	 * @return void
	 */
	public void revealTiles() {}

	/**
	 * Method for placing a flag when user left-clicks a tile
	 * @return void
	 */
	public void placeFlag() {}

	/**
	 * Method for couting adjacent mines for displaying number for player
	 * @return void
	 */
	public void countAdjacentMines(int row, int col) {
		int count = 0;
		for(int i = -1; i < 2; i++) {
			for (int j = -1; j < 2; j++) {
				if(grid[i][j].isHasMine()) {
					count++;
				}
			}
		}
		grid[row][col].setAdjacentMines(count);
	}

	/**
	 * Method for checking if the player has won or not
	 * @return void
	 */
	public void validateWin() {}
}
