package battleships;

import java.util.Scanner;

public class CLIView {
    private final Model model;
    private final Scanner scanner;
    
    public CLIView(Model model){
        this.model = model;
        this.scanner = new Scanner(System.in);
    }
    
    public void startGameLoop(){
        while (!model.getIsGameOver()) {
            displayBoard();
            System.out.println("Enter coordinates to shoot at (e.g. A1):");
            String choice = scanner.nextLine().trim().toUpperCase();
            if (!(choice.length() >= 2 && Character.isLetter((choice.charAt(0))) && choice.substring(1).matches("\\d+"))) { // Checks the input to make sure its valid (eg A1)
                System.out.println("Invalid coordinate");
                continue;
            }
            // Converts input to row/col indices
            int row = Integer.parseInt(choice.substring(1)) - 1;
            int col = choice.charAt(0) - 'A';
            if (!(row >= 0 && row < model.getBoardSize() && col >= 0 && col < model.getBoardSize())) {
                System.out.println("Coordinates not in board");
                continue;
            }
            model.cellClicked(row, col);
        }
        System.out.println("Game over in " + model.getAttempts() + " attempts!");
    }
    
    public void displayBoard(){
        char[][] board = model.getBoard();
        int size = model.getBoardSize();
        
        System.out.print("   ");
        for (int col = 0; col < size; col++) {
            char colLabel = (char) ('A' + col);
            System.out.print(" " + colLabel + " ");
        }
        System.out.println();
        
        for (int row = 0; row < size; row++) {
            System.out.printf("%2d ", row + 1); // Sets minimum width to 2 characters for formatting
            for (int col = 0; col < size; col++) {
                System.out.print("[" + board[row][col] + "]");
            }
            System.out.println();
        }
    }
}
