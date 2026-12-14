import java.io.*;
import java.util.*;

public class runner {
    private static final int MAX_OWNERS = 1;
    private static int ownerCount = 0;
    private static int customerCount = 0;
    private static ArrayList<UserData> UserList = new ArrayList<>();
    private static UserData currentActiveUser = null;

    public UserData getcurrActiveUser() {
        return currentActiveUser; 
    }

    private static void fillListWithLogins() throws IOException, Exception{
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
                if (ownerCount <= MAX_OWNERS) {
                    Owner o = new Owner(lineTokens[1].trim(), lineTokens[2].trim(), lineTokens[3], lineTokens[4], lineTokens[5]);
                    UserList.add(o);
                    ownerCount++;
                }
                
                else {
                    throw new Exception("Error; Can only have 1 owner.");
                }
            }
        }
        br.close();
    }

    private static String[] mainMenuPrint() {
        String[] PrintArr;

        if (currentActiveUser == null) {
            PrintArr = new String[]{"Sign in", "Bread catalog", "About us", "Contact"};
        } 
        else {
            PrintArr = new String[]{"Welcome ", "Bread catalog", "About us", "Contact", "Settings"};
        }

        for (int i = 0; i < PrintArr.length; i++) {
            if (i == 0) {
                System.out.println("q: quit");
            }
            if (PrintArr[0].trim().equals("Welcome")) {
                System.out.println(PrintArr[0] + " ");
                continue;
            }
            System.out.println((i + 1) + ": " + PrintArr[i]);
        }
            
        System.out.print("Enter the # of either choice:");
        
        return PrintArr;
    }

    public static boolean mainMenu(Scanner input) throws Exception {
        fillListWithLogins();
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
                if (Integer.parseInt(opt.trim()) == (i + 1)) {
                    break;
                }
                else if (i == arr.length - 1 && Integer.parseInt(opt.trim()) != (i + 1)) {
                    throw new Exception("Incorrect # option. Try again.");
                }
            }

            if (opt.trim().equals("1")) {
                System.out.println("Here");
                programDone = SignIn.SignInMenu(input);
            }
        }

        /*
        if (opt.trim().equals("1")) {
            System.out.println("Here");
            programDone = SignIn.SignInMenu(input);
        }
        */

        return programDone; 
    }
}