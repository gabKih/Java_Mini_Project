import java.util.Scanner;

public class MainForest {
    public static void main(String[] args) {

        // Creates the game board
        Board b = new Board();

        // Randomly place water, rocks, and trees on the board
        b.placeRandomCells('W', 5);  // W x5
        b.placeRandomCells('#', 10); // # x10
        b.placeRandomCells('T', 55); // T x55

        b.convertRandomTtoF(12);// Fx12, Tx43 (Randomly ignites 12 trees)

        System.out.println("----Forest Firefighter-----");

        while(b.countTrees() >= 0 && b.countFires() >= 0) {

            // Display the current board
            b.printBoard();

            //prompt the users input
            Scanner input = new Scanner(System.in);

            //prompt the users input the column
            System.out.print("Row to drop water: ");
            int row = input.nextInt();

            //Validate the users row input
            if ( row < 0 || row > 7) {
                System.out.print("invalid row coordinate.\nPlease reenter row coordinate in [0...7]: ");
                row = input.nextInt();
            }
            //prompt the users input the column value
            System.out.print("Column to drop water: ");
            int col = input.nextInt();

            //Validate the users column input
            if (col < 0 || col > 9) {
                System.out.print("Invalid column coordinate.\nPlease reenter column coordinate in [0...9]: ");
                col = input.nextInt();
            }

            // Create a Rules object to process fire and water interactions
            Rules changedgrid = new Rules(col, row, b);

            // Spread water based on player’s chosen coordinates
            changedgrid.spreadWater();

            if (b.countFires() >= 0) {
                System.out.println("You have extinguished " + changedgrid.getExtinguishedFiresCounter() + " fire(s).");
            }
            changedgrid.fireMarker();

            // Spread fire across the grid after water placement
            changedgrid.fireSpreader();


            // End simulation if the number of fires is 0
            if (b.countFires() == 0){ // We print the final grid
                b.printBoard(); // Display this message
                System.out.print("All fires are out.");

                //We then write how many trees remain
                System.out.println();
                System.out.println("number of trees: " + b.countTrees());
                break;
            }

            // End simulation if all trees are burned
            if (b.countTrees() == 0){
                b.printBoard();
                System.out.print("All trees are burnt.");

                System.out.println();
                System.out.println("number of trees: " + b.countTrees());
                break;
            }
        }

    }
}


