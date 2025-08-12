package battleships;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GUIView implements Observer {
    private final JFrame frame;
    private final JPanel panel;
    private JButton[][] buttons;
    private final Model model;
    private final int boardSize;
    private JLabel attemptsLabel;
    
    // Initialises the GUI and registers observer
    public GUIView(Model model){
        this.model = model;
        this.boardSize = model.getBoardSize();
        this.buttons = new JButton[boardSize][boardSize];
        frame = new JFrame("Battleships");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);
        frame.setResizable(false);
        panel = new JPanel();
        frame.getContentPane().add(panel);
        showGameUI(); // Draws the initial board GUI
        frame.setVisible(true);
        model.addObserver(this);
    }
   
    // Action listener for the cells
    public void setActionListener(int row, int col, ActionListener listener) {
        buttons[row][col].addActionListener(listener);
    }
    
    // Sets the game layout here once
    private void showGameUI(){
        panel.setLayout(new GridLayout(boardSize + 1, boardSize + 1));
        buttons = new JButton[boardSize][boardSize];
        panel.add(new JLabel());
        
        for (int col = 0; col < boardSize; col++) {
            char colLabel = (char) ('A' + col);
            panel.add(new JLabel(String.valueOf(colLabel), JLabel.CENTER));
        }
        
        for (int row = 0; row < boardSize; row++) {
            panel.add(new JLabel(String.valueOf(row + 1), JLabel.CENTER));
            for (int col = 0; col < boardSize; col++) {
                JButton button = new JButton(String.valueOf(model.getBoard()[row][col]));
                button.setEnabled(true);
                buttons[row][col] = button;
                panel.add(button);
            }
        }
        panel.repaint();
        panel.revalidate();
    }
    
    // Repaints the panel to just display a game over message
    private void showGameOverUI(){
        panel.removeAll();
        attemptsLabel = new JLabel("Game over in " + model.getAttempts() + " attempts", JLabel.CENTER);
        attemptsLabel.setFont(attemptsLabel.getFont().deriveFont(32f));
        panel.setLayout(new GridLayout(1, 1));
        panel.add(attemptsLabel);
        panel.repaint();
        panel.revalidate();
    }
    
    // If the game is not over on update then update the cell text and colour appropriatly rather than redrawing everything
    @Override
    public void update(Observable o, Object arg) {
        if(model.getIsGameOver()){
            showGameOverUI();
            return;
        }
        
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (String.valueOf(model.getBoard()[row][col]).equals("S")){
                    buttons[row][col].setBackground(Color.RED);
                    buttons[row][col].setText("");
                } else{
                    buttons[row][col].setText(String.valueOf(model.getBoard()[row][col]));
                }
            }
        }
       panel.repaint();
    }
}
  