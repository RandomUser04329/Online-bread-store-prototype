import java.io.*;
import java.util.*;

public class runner {
private static int ownerCount = 0;
    private static int customerCount = 0;
    // UserList holds all Customers and the owner within the program from the Login-info.txt file.
    private static ArrayList<UserData> UserList = new ArrayList<>();
    
    // BreadList that holds all current bread items in the store.
    private static ArrayList<Bread> BreadList = new ArrayList<>();

    //-------------------------------------------
    // When someone loads the program at first start, this runs automatically and contains all login data.
    // This method loads the UserList file with login data of each user to use for the rest of the program.
    public static void fillListWithLogins() throws IOException, Exception {
        BufferedReader br = new BufferedReader(new FileReader(new File("Login-info.txt")));

        if (!(new File("Login-info.txt").exists())) {
            throw new IOException("The given file does not exist.");
        }

        while (br.ready()) {
            String fileLine = br.readLine();
            int colonIndex = fileLine.indexOf(":");
            String fixedLine = fileLine.substring(colonIndex + 1);
            String[] lineTokens = fixedLine.trim().split(",");
            
            if (lineTokens[0].trim().equals("Customer")) {
                Customer c = new Customer(lineTokens[1].trim(), lineTokens[2].trim(), lineTokens[3], lineTokens[4], lineTokens[5]);
                UserList.add(c);
                customerCount++;
            }
            else if (lineTokens[0].trim().equals("Owner")) {
                Owner o = new Owner(lineTokens[1].trim(), lineTokens[2].trim(), lineTokens[3], lineTokens[4], lineTokens[5]);
                UserList.add(o);
                ownerCount++;
            }
        }
        br.close();
    }

    // The current running user (the signed in user)
    private static UserData currentActiveUser = null;

    public static UserData getcurrActiveUser() {
        return currentActiveUser; 
    }

    public static void setCurrentActiveUser(UserData newUser) {
        currentActiveUser = newUser;
    }

    public static ArrayList<UserData> getUserList() {
        return UserList;
    }

    public static void AddACustomer(UserData c) {
        UserList.add(c);
    }
    //-------------------------------------------
    
    // When the user loads the Bread catalog option, This method will automatically fill up the arraylist with current bread data from the breadcatalog text file
    public static void fillListWithBreadData() throws IOException, Exception {
        BufferedReader br = new BufferedReader(new FileReader("BreadCatalog.txt"));

        if (!(new File("BreadCatalog.txt")).exists()) {
            throw new IOException("Bread Catalog file does not exist.");
        }

        while (br.ready()) {
            String line = br.readLine();

            if (line.contains(",")) {
                String[] lineParts = line.split(",");
                Bread b = new Bread(lineParts[0].trim(), lineParts[1].trim(), Double.parseDouble(lineParts[2]));
                BreadList.add(b);
            }

        }

        br.close();
    }

    public static void printBreadFlavors() {
        for (int i = 0; i < BreadList.size(); i++) {
            System.out.println(BreadList.get(i).getBreadFlavor());
        }
    }
    
    public static ArrayList<Bread> getBreadList() {
        return BreadList;
    }
    //-------------------------------------------


    private static void mainMenuPrint() {
        String[] PrintArr;

        if (currentActiveUser == null) {
            PrintArr = new String[]{"Sign in", "Bread catalog", "About us", "Contact"};
        } 
        else {
            PrintArr = new String[]{"Welcome ", "Bread catalog", "About us", "Contact"};
        }

        if (currentActiveUser == null) {
            System.out.println("c: Create an account");
        }

        for (int i = 0; i < PrintArr.length; i++) {
            if (i == 0 && currentActiveUser != null) {
                System.out.println("Welcome, " + currentActiveUser.getUserName());
                continue;
            }

            System.out.println((i) + ": " + PrintArr[i]);
        }
            
        System.out.println("Enter q to Quit.");
        System.out.print("Enter the # of either choice: ");
    }

    public static boolean mainMenu(Scanner input) throws Exception {
        System.out.println("----Doughlicious Bread----");
        boolean programDone = false;
        String opt = "";

        while (programDone == false) {
            mainMenuPrint();
            opt = input.next();

            if (opt.trim().equals("q")) {
                programDone = true;
                return programDone;
            }
            else if (opt.trim().equals("c")) {
                CreateAccount.createAccountOperation(input);
            }
            else if (opt.trim().equals("0")) {
                SignIn.SignInMenu(input);
            }
            else if (opt.trim().equals("1")) {
                BreadMarket.StartMarket(input);
            }
            else if (opt.trim().equals("2")) {
                AboutUs.AboutUsPage(input);
            }
            else if (opt.trim().equals("3")) {
                Contact.ContactPage(input);
            }
            else {
                throw new IOException("Selected option does not match any of the given options. Try again.");
            }
        }

        return programDone;
    }
}