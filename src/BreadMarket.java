import java.io.*;
import java.util.*;

public class BreadMarket {

    private static boolean viewBreadData(Bread b, Scanner c) {
        System.out.println(b.toString());
        System.out.println("Press ENTER to continue.");
        String cont = c.next();

        // WHY THE FUCK IS THIS NOT LETTING IT SKIP.
        if (cont.trim().equals("") || !cont.trim().equals("")) {
            return false;
        }

        return false;
    }

    private static Bread validateBreadName(String name) throws IOException {
        ArrayList<Bread> breadList = runner.getBreadList();

        for (int i = 0; i < breadList.size(); i++) {
            if (name.trim().strip().equalsIgnoreCase(breadList.get(i).getBreadName().trim().strip())) {
                return breadList.get(i);
            }
        }

        return null;
    }

    public static void StartMarket(Scanner input) throws Exception {
        input.reset();
        System.out.println("---Bread Items---");
        runner.printBreadNames();
        String breadName = "";
        Bread foundBreadItem = null;
        boolean marketProgram = false;

        System.out.println("Enter q to go back.");
        System.out.print("Enter the name of the bread to get more info of it:");
        while (marketProgram == false) {
            breadName = input.nextLine();

            if (!breadName.equals("")) {
                if (breadName.trim().equalsIgnoreCase("q")) {
                    marketProgram = true;
                    break;
                }
                foundBreadItem = validateBreadName(breadName);
            }

            if (foundBreadItem != null) {
                marketProgram = viewBreadData(foundBreadItem, input);
                breadName = "";
                foundBreadItem = null;
            }
        }
    }
}
