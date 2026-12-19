import java.io.*;
import java.util.*;

public class runner {
private static int ownerCount = 0;
    private static int customerCount = 0;
    // UserList holds all Customers and the owner within the program from the Login-info.txt file.
    private static ArrayList<UserData> UserList = new ArrayList<>();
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

    private static String[] mainMenuPrint() {
        String[] PrintArr;

        if (currentActiveUser == null) {
            PrintArr = new String[]{"Sign in", "Bread catalog", "About us", "Contact", "Settings"};
        } 
        else {
            PrintArr = new String[]{"Welcome ", "Bread catalog", "About us", "Contact", "Settings"};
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
            
        System.out.println("q: Quit");
        System.out.print("Enter the # of either choice:");
        
        return PrintArr;
    }

    public static boolean mainMenu(Scanner input) throws Exception {
        boolean programDone = false;
        String opt = "";

        while (programDone == false) {
            String[] arr = mainMenuPrint();
            opt = input.next();

            if (opt.trim().equals("q")) {
                programDone = true;
                return programDone;
            }

            for (int i = 0; i < arr.length; i++) {
                if (Integer.parseInt(opt.trim()) == (i)) {
                    break;
                }
                else if (i == arr.length - 1 && Integer.parseInt(opt.trim()) != (i + 1)) {
                    throw new Exception("Incorrect # option. Try again.");
                }
            }

            if (opt.trim().equals("c")) {
                CreateAccount.createAccountOperation(input);
            }
            else if (opt.trim().equals("0")) {
                SignIn.SignInMenu(input);
            }
        }

        return programDone; 
    }
}