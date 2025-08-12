package battleships;

class Coordinate {
    private final int row;
    private final int col;
    private boolean isHit = false;
    
    public Coordinate(int row, int col){
        this.row = row;
        this.col = col;
    }
    
    public int getRow() {
    return row;
    }

    public int getCol() {
    return col;
    }
    
    public void hitCoord(){
        isHit = true;
    }
    
    public boolean getIsHit(){
        return isHit;
    }
}
