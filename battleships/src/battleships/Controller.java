package battleships;

public class Controller {
    private GUIView view;
    private Model model;
    
    public Controller(GUIView view, Model model){
        this.model = model;
        this.view = view;
        int size = model.getBoardSize();
        // Set up an action listener for every cell in the GUI grid
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                int r = row;
                int c = col;
                // When a GUI cell is clicked, notify the model with the position
                view.setActionListener(r, c, e -> {
                    model.cellClicked(r, c);
                });
            }
        }
    }
}
