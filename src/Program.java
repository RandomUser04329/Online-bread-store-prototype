import java.io.*;
import java.util.*;

public class Program {
    private static final int MAX_OWNERS = 1;
    private static int ownerCount = 0;
    private static int customerCount = 0;
    private static ArrayList<UserInfo> UserList = new ArrayList<>();
    private static UserInfo currentActiveUser = null;

    public Program() throws IOException, Exception {
        fillListWithLogins();
    }

    protected static ArrayList<UserInfo> getUserList() {
        return UserList;
    }
    
    private void fillListWithLogins() throws IOException, Exception{
        BufferedReader br = new BufferedReader(new FileReader(new File("Login-info.txt")));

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
                if (ownerCount < MAX_OWNERS) {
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

    private String[] menuPrint() {
        String[] PrintArr = null;

        if (currentActiveUser == null) {
            PrintArr = new String[]{"Sign in", "Bread catalog", "About us", "Contact"};
        } 
        else {
            PrintArr = new String[]{"Welcome ", "Bread catalog", "About us", "Contact", "Settings"};
        }

        if (PrintArr != null) {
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
        }
        
        System.out.print("Enter the # of either choice:");
        
        return PrintArr;
    }

    protected Boolean promptMainMenu(Scanner input) throws Exception {
        Scanner inp = new Scanner(System.in);
        boolean programDone = false;

        while (programDone == false) {
            String[] arr = menuPrint();
            int opt = inp.nextInt();

            if (Integer.toString(opt).trim().equals("q")) {
                programDone = true;
                opt = 0;
            }
            else {
                for (int i = 0; i < arr.length; i++) {
                    if (opt == i) {
                        break;
                    }
                    else if (i == arr.length - 1 && opt != i) {
                        throw new Exception("Incorrect # option. Try again.");
                    }
                }
            }

            
            if (!(Integer.toString(opt).trim().equals("q"))) {
                if (opt == 1) {
                    UserCreation.signIn(input);
                }
            }
            
        }


        return programDone; 

    }

}