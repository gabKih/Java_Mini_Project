Board Class

The Board class is responsible for creating and managing the 8$\times$10 grid used throughout the simulation. The class defines ROWS and COLS as constants to simplify indexing and ensure fixed memory allocation for the 2D array. When a Board object is created, the constructor calls a method that fills the entire matrix with the placeholder character (.) so the initialization step executes only once.
The placeRandomCells method randomly distributes specific characters on the grid, such as trees (T), water (W), and rocks #. It takes the character and a target count as input and attempts placement until the required amount has been inserted. Each iteration selects random row and column values, checks if the cell is empty, and places the character only if the position currently stores (.). This prevents overwriting previously assigned cells and ensures balanced distribution.
The convertRandomTtoF method ignites a fixed number of trees by selecting random coordinates and converting any valid (T) found into (F). This continues until the required number of fires has been created.
Additional utility methods countTrees and countFiresit erate through the entire grid and track how many trees and fires remain. These values determine when the simulation ends. The \texttt{printBoard} method formats the grid with row and column indices for readability.

Rules Class

The Rules class processes user interaction through the water-drop coordinates and applies the simulation rules that determine how water and fire behave. It stores the targeted coordinates, a reference to the Board, and a counter tracking extinguished fires.
The \texttt{spreadWater} method retrieves the grid and evaluates how water propagates. Water cannot overwrite rock (#) or existing water (W). If the selected cell contains fire (F), it becomes water (W) and the counter increases. Water then spreads outward in four directions until blocked by rock or water. Any fire encountered becomes water and is counted.
The \texttt{fireMarker} method scans the grid and replaces all remaining fire cells (F) with a temporary marker (P). This distinguishes old fires from new ones in the next cycle.
The \texttt{fireSpreader} method simulates fire expansion. For each tree (T), the method checks for an adjacent temporary fire marker (P). If found, a random probability determines whether the tree ignites (75\% chance). After evaluation, all P markers are replaced with empty cells (.).
The ordered cycle \texttt{spreadWater → fireMarker → fireSpreader} ensures clean updates without interference.

MainForest Class

The MainForest class manages the simulation flow and connects user input with board and rule mechanics. When the program starts, it creates a Board and populates it with random water, rocks, and trees, then converts some trees into fire.
Inside the main loop, the grid is printed and the user provides row/column coordinates for water placement. After validation, a Rules object is created, and water spreading and counting is applied. Then \texttt{fireMarker} and \texttt{fireSpreader} simulate the next fire cycle.
The loop continues while both trees and fires exist. If fires reach zero, the user wins. If all trees burn, the simulation ends with a loss.
MainForest acts as the controller that synchronizes user actions, rule processing, and stopping conditions.

