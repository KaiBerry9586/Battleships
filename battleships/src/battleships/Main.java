package battleships;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Model model = null;
        String choice;
        
        while (model == null) {
            System.out.println("Load ships from file? (y/n):");
            choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("y")){
                System.out.println("File name?:");
                choice = scanner.nextLine();
                model = new Model(choice); // Attempt to load from input file
                List<String> loadingShipsErrors = model.getLoadShipsFromFileErrors();
                if(loadingShipsErrors.isEmpty()){
                    System.out.println("Successfully loaded ships from file");
                } else {
                    for (String error : loadingShipsErrors){
                        System.out.println(error); // Display all errors if loading from file isnt possible
                    }
                    model = null; // Make model null so users are promted again
                }
            } else if (choice.equalsIgnoreCase("n")){
                System.out.println("Loading random ships");
                model = new Model();
            } else{
                System.out.println("Invalid choice");
            }
        }
        
        while (true) {
            System.out.println("Choose GUI or CLI:");
            choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("GUI")){
                GUIView view = new GUIView(model);
                Controller controller = new Controller(view, model);
                break;
            } else if (choice.equalsIgnoreCase("CLI")){
                CLIView CLIView = new CLIView(model);
                CLIView.startGameLoop();
                break;
            } else{
                System.out.println("Invalid choice");
            }
        }
    }
}
