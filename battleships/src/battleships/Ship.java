package battleships;

import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final List<Coordinate> coordinates; // The coordinates the ships uses
    private boolean isSunk = false;
    
    public Ship(List<Coordinate> coordinates){
        this.coordinates = new ArrayList<>(coordinates);
    }
    
    public boolean occupiesCoordinate(int row, int col) {
    for (Coordinate coord : coordinates) {
        if (coord.getRow() == row && coord.getCol() == col) {
            return true;
        }
    }
    return false;
    }
    
    public boolean getIsShipSunk(){
        return isSunk;
    }
    
    public void registerShipHit(int row, int col){
        for (Coordinate coord: coordinates) {
            if (coord.getRow() == row && coord.getCol() == col){
                coord.hitCoord();
                break;
            }
        }
        // After a ship is hit check if all coords are now hit and sink the ship if they are
        boolean allHit = true;
        for (Coordinate coord: coordinates) {
            if (!coord.getIsHit()){
                allHit = false;
                break;
            }
        }
        
        if (allHit) {
            isSunk = true;
        }
    }
    
    public List<Coordinate> getCoordinates() {
        return coordinates;
    }
}
