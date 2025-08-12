package battleships;

import java.util.List;
import java.util.Observable;

public class Model extends Observable {
    private final Board board = new Board();
    private int attempts = 0;
    private boolean isGameOver = false;
    private List<String> loadShipsFromFileErrors;
    
    public Model(){
        board.placeRandomShips();
        checkInvariants();
    }
    
    public Model(String filename){
        loadShipsFromFileErrors = board.loadShipsFromFile(filename);
        assert loadShipsFromFileErrors != null : "Error list is null";
        checkInvariants();
    }  
    
    private void checkInvariants(){
        assert board != null : "Board must not be null"; // Board must always exist
        assert attempts >= 0; // Attempts must never be negative
        if (isGameOver) {
            assert board.allShipsSunk() : "All ships must be sunk for the game to be over"; // If the game is over, all ships must be sunk
        }
    }
    
    public List<String> getLoadShipsFromFileErrors(){  
        List<String> errors = loadShipsFromFileErrors;
        assert errors != null : "Error list is null"; // Errors must never be null
        return errors;
    }
    
    public int getBoardSize(){
        int gridSize = board.getGridSize();
        assert gridSize > 0 : "Grid size needs to be positive"; // Assert statement here to make sure the board method doesnt change the gridsize to an invalid one
        // 0 used so if the gridsize is changed manually to 15 for example, the game will work without any other changes
        checkInvariants();
        return gridSize;
    }
    
    public char[][] getBoard(){
        char[][] board_grid = board.getGrid();
        // No boardgrid check because checkinvariants does it
        checkInvariants();
        return board_grid;
    }
    
    public void cellClicked(int row, int col){
        assert row >= 0 && row < getBoardSize() : "Row value invalid"; // Row must be a number between 0 and the board grid size
        assert col >= 0 && col < getBoardSize() : "Col value invalid"; // Col must be a number between 0 and the board grid size
        // For this game grid size is 10, again done like this so if the grid size is manally changed then the assertion will work correctly
        
        char cell = board.getGrid()[row][col];
        
        if (cell != ' ') return; // Ignore already clicked cells
        if (!board.hasShipAtCellClicked(row, col)) {
            board.updateGridCell(row, col, 'M'); // Register as miss
        }
        attempts++;
        
        if (board.allShipsSunk()){
            isGameOver = true;
        }
        setChanged();
        notifyObservers();
        checkInvariants();
        // No boardgrid check because checkinvariants does it
    }
    
    // No assertions for next 2 methods as they are only getters for data in this class
    public boolean getIsGameOver(){
        return isGameOver;
    }
    
    public int getAttempts(){
        return attempts;
    }
}
