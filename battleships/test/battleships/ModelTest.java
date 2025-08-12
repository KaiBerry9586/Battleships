package battleships;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ModelTest {
    
    // This test is to check that the model is initialised correctly 
    @Test
    public void testInitialModelState() {
        Model model = new Model();
        
        assertEquals(0, model.getAttempts(), "Attempts should initialise as 0");
        assertFalse(model.getIsGameOver(), "Game should not be over on initialise");
        assertNotNull(model.getBoard(), "Board should be initialed");
        assertTrue(model.getBoardSize() > 0, "Board size should be more than 0");
    }
    
    // This test is to check that once a coordinate has been chosen once, choosing it again doesnt do anything
    @Test
    public void testSameGuessCoordsAttempts() {
        Model model = new Model();
        
        int previousAttempts = model.getAttempts();
        model.cellClicked(1,1);
        assertEquals(previousAttempts + 1, model.getAttempts(),"First clicked cells should increase attempts by 1");
        assertFalse(model.getIsGameOver(), "Game should not be over after only one guess");
        previousAttempts = model.getAttempts();
        model.cellClicked(1,1);
        assertEquals(previousAttempts, model.getAttempts(),"Repeated cells clicked should not increase attempts");
        assertFalse(model.getIsGameOver(), "Game should not be over after clicking a repeated cell");
    }
    
    // This test is to check that a file can be loaded correctly and once all ships coords have been chosen, the game ends
    @Test
    public void testGameOverWithInputFile() {
        Model model = new Model("ships_file.txt");
        
        // Valid ship with length 5
        model.cellClicked(0,0);
        model.cellClicked(0,1);
        model.cellClicked(0,2);
        model.cellClicked(0,3);
        model.cellClicked(0,4);
        
        // Valid ship with length 4
        model.cellClicked(2,2);
        model.cellClicked(3,2);
        model.cellClicked(4,2);
        model.cellClicked(5,2);
        
        // Valid ship with length 3
        model.cellClicked(7,0);
        model.cellClicked(7,1);
        model.cellClicked(7,2);
        
        // Valid ship with length 2
        model.cellClicked(5,5);
        model.cellClicked(5,6);
        
        // Valid ship with length 2
        model.cellClicked(9,9);
        model.cellClicked(8,9);
        
        assertEquals(model.getAttempts(), 16, "Attempts should now be 16");
        assertTrue(model.getIsGameOver(), "Game should now be over");
    }
    
}
