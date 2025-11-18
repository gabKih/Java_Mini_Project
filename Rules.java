import java.util.Random;

public class Rules {
    // Instance variables for user input and board reference
    private final int col, row;
    Board forest;
    int extinguishedFiresCounter = 0;

    // Constructor initializes coordinates and links to the board
    public Rules(int col, int row, Board forest) {
        this.col = col;
        this.row = row;
        this.forest = forest;
    }

    public int getExtinguishedFiresCounter() { // <--- getter to read the value of ExtinguishedFiresCounter
        return extinguishedFiresCounter;
    }

    public char[][] spreadWater() {
        char[][] waterGrid = forest.getGrid(); // Get the board’s 2D grid

        if (waterGrid[row][col] != 'W' && waterGrid[row][col] != '#') { // Water spreads only if the target cell isn't water or rock

            // If the selected cell is Fire, it turns into Water
            if (waterGrid[row][col] == 'F') {
                waterGrid[row][col] = 'W';
                extinguishedFiresCounter++;
            }

            // We then decrement through the row from the user input
            for (int i = row - 1; i >= 0; i--) {

                // Spread upward until blocked by water or rock
                if (waterGrid[i][col] == 'W' || waterGrid[i][col] == '#') {
                    break;
                }

                // All F characters affected by rule, turn into W
                if (waterGrid[i][col] == 'F') {
                    waterGrid[i][col] = 'W';
                    extinguishedFiresCounter++;
                }
            }

            // Apply same logic horizontally to the left
            for (int j = col - 1; j >= 0; j--) {

                if (waterGrid[row][j] == '#' || waterGrid[row][j] == 'W') {
                    break;
                }

                if (waterGrid[row][j] == 'F') {
                    waterGrid[row][j] = 'W';
                    extinguishedFiresCounter++;
                }
            }

            // The same logic is used for incrementing
            for (int i = row + 1; i <= 7; i++) {
                if (waterGrid[i][col] == 'W' || waterGrid[i][col] == '#') {
                    break;
                }

                if (waterGrid[i][col] == 'F') {
                    waterGrid[i][col] = 'W';
                    extinguishedFiresCounter++;
                }
            }

            // Spread horizontally to the right until blocked
            for (int j = col + 1; j <= 9; j++) {
                if (waterGrid[row][j] == '#' || waterGrid[row][j] == 'W') {
                    break;
                }

                if (waterGrid[row][j] == 'F') {
                    waterGrid[row][j] = 'W';
                    extinguishedFiresCounter++;
                }
            }
        }
        return waterGrid;
    }

    public char[][] fireMarker() {
        // Get the current grid and mark all fires temporarily as 'P'
        char[][] markFire = spreadWater();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                if (markFire[i][j] == 'F') {
                    markFire[i][j] = 'P'; // Mark current fire cells as 'P' for processing
                }
            }
        }
        return markFire;
    }

    public void fireSpreader() {
        final double fireProbability = 0.75; // the probability value is set to a constant

        Random probability = new Random();
        double randomChance = probability.nextDouble(); // random double value from 0 to 0.99

        boolean isNextToFire; // Flag to check if a tree has a fire as a neighbour

        char[][] fireSpread = fireMarker();

        // Loop through the grid to check trees near fires
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                if (fireSpread[i][j] == 'T') {

                    // Check if tree has fire ('P') to its east or west
                    if (j < 9 && fireSpread[i][j + 1] == 'P' || j > 0 && fireSpread[i][j - 1] == 'P') {
                        isNextToFire = true;

                        // same logic for rows north and south
                    } else if (i < 7 && fireSpread[i + 1][j] == 'P' || i > 0 && fireSpread[i - 1][j] == 'P') {
                        isNextToFire = true;

                        // Otherwise, if not adjacent to fire
                    } else {
                        isNextToFire = false;
                    }

                    if (isNextToFire) { // We check whether the tree can get on fire
                        if (randomChance <= fireProbability) { // Ignite the tree if random chance passes
                            fireSpread[i][j] = 'F';
                        }
                    }
                }
            }
        }

        // Temporary fire markers ('P') turn into empty cells ('.'), as specified in the rules.
        for (int g = 0; g < 8; g++) {
            for (int k = 0; k < 10; k++) {
                if (fireSpread[g][k] == 'P') {
                    fireSpread[g][k] = '.';
                }
            }
        }
    }
}
