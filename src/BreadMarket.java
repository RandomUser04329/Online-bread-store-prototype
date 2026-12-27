import java.io.*;
import java.util.*;

public class BreadMarket {

    private static void viewBreadData(Bread b, Scanner c) {
        System.out.println(b.toString());
        String cont = "";

        while (cont.equals("")) {
            System.out.println("Type c to continue.");
            cont = c.next(); 
            
            if (!cont.trim().equalsIgnoreCase("c")) {
                System.out.println("Error on input. Try again.");
                cont = "";
            }
            else {
                break;
            }
        }

        
    }

    private static Bread validateBreadFlavor(String flavor) throws IOException {
        ArrayList<Bread> breadList = runner.getBreadList();

        for (int i = 0; i < breadList.size(); i++) {
            if (flavor.trim().strip().equalsIgnoreCase(breadList.get(i).getBreadFlavor().trim().strip())) {
                return breadList.get(i);
            }
        }

        return null;
    }

    public static void StartMarket(Scanner input) throws Exception {
        String breadFlavor = "";
        Bread foundBreadItem = null;
        boolean marketProgram = false;

        while (marketProgram == false) {
            System.out.println("---Bread Items---");
            runner.printBreadFlavors();
            System.out.println("Enter q to go back.");
            System.out.print("Enter either of the flavors for info:");
            breadFlavor = input.next();

            if (!breadFlavor.equals("")) {
                if (breadFlavor.trim().equalsIgnoreCase("q")) {
                    marketProgram = true;
                    break;
                }
                foundBreadItem = validateBreadFlavor(breadFlavor);
            }

            if (foundBreadItem != null) {
                viewBreadData(foundBreadItem, input);
                System.out.println("here");
                breadFlavor = "";
                foundBreadItem = null;
                marketProgram = false;
            }
        }
    }
}
