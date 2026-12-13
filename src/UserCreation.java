import java.util.ArrayList;
import java.util.Scanner;

public class UserCreation {

    protected static String signInPassword(Scanner inp) {
        String pw = "";
        System.out.print("Enter password: ");
        pw = inp.nextLine();

        return pw;
    }

    protected static String signInUserName(Scanner inp) {
        String userName = "";
        System.out.print("Enter username: ");
        userName = inp.nextLine();
        System.out.println(userName);

        return userName;
    }

    private static void CreateNewLogin() {

    }

    protected static void signIn(Scanner inp) {
        Customer c = new Customer("", "", "", "", "");
        String userName = "";
        String pw = "";
        String[] menu = {"Username", "Password"};
        boolean operationDone = false;
        int option = 0;


        while (operationDone == false) {
            System.out.println("Sign in");
            for (int i = 0; i < menu.length; i++) {
                if (menu[i].equals("Username") && !userName.equals("")) {
                    continue;
                }
                else if (menu[i].equals("Password") && !userName.equals("")) {
                    continue;
                }

                System.out.println((i + 1) + ": " + menu[i]);
            }
            System.out.println("Type the # option of either of the options.");
            System.out.println("Newcomer? Type CREATE to create an account!");

        
            option = inp.nextInt();
            if (Integer.toString(option).equalsIgnoreCase("create")) {
                CreateNewLogin();
                operationDone = true;
            }
            else if (option == 1) {
                userName = signInUserName(inp);
            }
            else if (option == 2) {
                pw = signInPassword(inp);
            }

            if (!(userName.equals("")) && !(pw.equals(""))) {
                ArrayList<UserInfo> uList = Program.getUserList();

                for (int i = 0; i < uList.size(); i++) {
                    if (uList.get(i).getUserName().equals(userName) && uList.get(i).getUserpassword().equals(pw)) {
                        operationDone = true;
                        System.out.println("Success.");
                        break;
                    }
                }
                
            }
            
        }
    }
}
