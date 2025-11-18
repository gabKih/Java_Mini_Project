import java.util.Random; // for randomizing cell placement on the grid

public class Board {
    private static final int ROWS = 8;
    private static final int COLS = 10;
    private char[][] grid = new char[ROWS][COLS];// Matrix of 8x10


    // constructor
    public Board() {
        initializeEmptyGrid();
    }

    // Fills all cells with '.' to represent empty spaces
    private void initializeEmptyGrid() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                grid[r][c] = '.';
            }
        }
    }


    // Randomly, places the specified character in empty cells up to the given count (-> MainForest)
    public void placeRandomCells(char ch, int count) {
        Random rand = new Random();
        int placed = 0; // Tracks how many characters have been placed so far

        while (placed < count) {
            // Random number between 0 and (n-1)
            int r = rand.nextInt(ROWS); // 0 - 7
            int c = rand.nextInt(COLS); // 0 - 9

            // Ensure the character is only placed in empty cells
            if (grid[r][c] == '.') {  // only empty cells
                grid[r][c] = ch;
                placed++;
            }
        }
    }

    // Randomly, converts a given number of 'T' cells into 'F' to simulate ignition
    public void convertRandomTtoF(int count) {
        Random rand = new Random();
        int converted = 0;

        while (converted < count) {
            int r = rand.nextInt(ROWS);
            int c = rand.nextInt(COLS);

            if (grid[r][c] == 'T') {
                grid[r][c] = 'F';
                converted++;
            }
        }

    }

    // Returns the current grid state
    public char[][] getGrid() {
        return grid;
    }

    public int countTrees() {
        int countTrees = 0; // Counter for the number of tree cells
        for (int i = 0; i < 8; i++) { // We iterate through the rows
            for (int j = 0; j < 10; j++) {  // We iterate through the columns
                if (grid[i][j] == 'T') {  // Increment counter for each 'T' found
                    countTrees++;
                }
            }
        }
        return countTrees;
    }

    // Counts the number of fire cells ('F')
    public int countFires() {
        int curentNumber = 0;
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                if (grid[i][j] == 'F') {
                    curentNumber++;
                }
            }
        }
        return curentNumber;
    }


    // Displays the grid with row and column indices, easier to find coordinates for spreadWater.
    public void printBoard () {

        System.out.print("  ");
        for (int g = 0; g < COLS; g++) {
            System.out.print(g + " ");
        }
        System.out.println();

        for (int r = 0; r < ROWS; r++) {
            System.out.print(r + " ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(grid[r][c] + " ");
            }
            System.out.println();
        }
    }
}