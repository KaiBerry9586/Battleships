package battleships;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Board {
    private final int size = 10;
    private final char[][] grid = new char[size][size];
    private final List<Ship> ships = new ArrayList<>();
    private final List<Integer> shipLengths = new ArrayList<>(List.of(5, 4, 3, 2, 2)); // These is the allowed ship configuration

    public Board(){
        for (int row = 0; row < size; row++){
            for (int col = 0; col < size; col++){
                grid[row][col] = ' ';
            }
        } 
    }

    public int getGridSize(){
        return size;
    }
    
    public char[][] getGrid(){
        return grid;
    }
    
    public void placeRandomShips(){
        Random random = new Random();
        
        for (int length : shipLengths) {
            boolean isPlaced = false;
            while (!isPlaced){
                boolean isHorizontal = random.nextBoolean(); // Random orientation
                List<Coordinate> coords = new ArrayList<>();
                int row = random.nextInt(size); // Random row start posistion
                int col = random.nextInt(size); // Random col start position
                
                // Calculates the ships posistion
                for (int i = 0; i < length; i++){
                    int nextRow = isHorizontal ? row : row + i;
                    int nextCol = isHorizontal ? col + i : col;
                    coords.add(new Coordinate(nextRow, nextCol));
                }
                
                // If ship overlaps another ship or goes off board then restart loop for current ship
                if (isValidPlacement(coords)) {
                    ships.add(new Ship(coords));
                    isPlaced = true;
                }
            }
        }

    }
    
    // Method that checks if ship overlaps another ship or goes off the board using the ships coords
    private boolean isValidPlacement(List<Coordinate> coords){
        for (Coordinate coord : coords) {
            int row = coord.getRow();
            int col = coord.getCol();
            if (row >= size || col >= size || row < 0 || col < 0) {
                        return false;
            }
        }
        for (Ship ship : ships) {
            for (Coordinate coord : coords) {
                if (ship.occupiesCoordinate(coord.getRow(), coord.getCol())) {
                    return false;
                }
            }
                    
        }
        return true;
    }
    
    public List<String> loadShipsFromFile(String filename){
        List<String> errors = new ArrayList<>(); // List of errors that is returned and displayed from the main file to keep with MVC principle
        boolean fileFound = true;
        
        // Conditions to log file to tell the user about file format errors like intersecting ships, too many ships/ wrong configuration etc..
        try (Scanner scanner = new Scanner(new File(filename))){
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty())continue;
                
                String[] fileCoords = line.split(" ");
                if (fileCoords.length % 2 != 0) {
                    errors.add("Ship coords are not even at line " + line);
                    continue;
                }
                
                List<Coordinate> coords = new ArrayList<>();
                
                try {
                    for (int i = 0; i < fileCoords.length; i += 2) {
                        coords.add(new Coordinate(Integer.parseInt(fileCoords[i]), Integer.parseInt(fileCoords[i + 1])));
                    }
                } catch (NumberFormatException e) {
                    errors.add("Invalid number on line " + line);
                    continue;
                }
                int length = coords.size();
                if (!shipLengths.contains(length)) {
                    errors.add("Unexpected ship length " + length + " at line " + line);
                    continue;
                }
                // Uses same method as randomly placed ships to check for overlaps etc...
                if (!isValidPlacement(coords)) {
                    errors.add("Ship goes off the board or overlaps another ship at line " + line); 
                    shipLengths.remove(Integer.valueOf(length));
                    continue;
                } 
                ships.add(new Ship(coords));
                shipLengths.remove(Integer.valueOf(length));
            }
        } catch (FileNotFoundException e){
            errors.add("File not found");
            fileFound = false;
        }
        if (fileFound && (ships.size() > 5 || !shipLengths.isEmpty())) {
            errors.add("Invalid ships: You must have 5 ships with lengths 5, 4, 3, 2, 2");
        }
        return errors;
    }

    // Updates what is stored in the grid cell
    public void updateGridCell(int row, int col, char type) {
       grid[row][col] = type; 
    }
    
    // Checks if a ship is at the cell at row,col and handles hits accordingly
    public boolean hasShipAtCellClicked(int row, int col) {
    for (Ship ship : ships) {
        if (ship.occupiesCoordinate(row, col)) {
            ship.registerShipHit(row, col);
            updateGridCell(row, col, 'H');
           
        
        if (ship.getIsShipSunk()) {
            for (Coordinate coord: ship.getCoordinates()) {
                updateGridCell(coord.getRow(), coord.getCol(), 'S');
            }
        }
        return true;
        }
    }
    return false;
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if(!ship.getIsShipSunk()) return false;
        }
        return true;
    }
    
}
