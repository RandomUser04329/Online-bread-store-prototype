import java.util.*;

public class SignIn {
    private static String userName = "";
    private static String pw = ""; 
    private static String dob = "";

    private static String signInUsername(Scanner input) throws Exception {
        ArrayList<UserData> tempList = runner.getUserList();
        String userN = "";

        while (userN.equals("")) {
            System.out.print("Enter your username: ");
            userN = input.next();
            
            for (int i = 0; i < tempList.size(); i++) {
                if (tempList.get(i).getUserName().trim().equalsIgnoreCase(userN)) {
                    break;
                }
                else {
                    if (i == tempList.size() - 1){
                        throw new Exception("Could not find the matching username.");
                    }
                }
            }

        }

        return userN;
    }   

    private static String signInPW(Scanner input) throws Exception{
        ArrayList<UserData> tempList = runner.getUserList();
        String userPW = "";

        while (userPW.equals("")) {
            System.out.print("Enter your Password: ");
            userPW = input.next();
            
            for (int i = 0; i < tempList.size(); i++) {
                if (tempList.get(i).getUserpassword().trim().equalsIgnoreCase(userPW)) {
                    break;
                }
                else {
                    if (i == tempList.size() - 1){
                        throw new Exception("Password is not available.");
                    }
                }
            }
        }

        return userPW;
    }



    private static void SignInMenuPrint() {
        String[] signInPrint = {"Username", "Password"};

        if (!(userName.equals(""))) {
            System.out.println("0: " + signInPrint[0] + " (" + userName + ")");
        }
        else {
            System.out.println("0: " + signInPrint[0]);
        }
        if (!(pw.equals(""))) {
            System.out.print("1: " + signInPrint[1] + " (");
            for (int j = 0; j < pw.length(); j++) {
                System.out.print("*");
            }
            System.out.println(")");
        }
        else {
            System.out.println("1: " + signInPrint[1]);
        }

        System.out.print("Enter the # of either options: ");
    }

    public static void SignInMenu(Scanner input) throws Exception {
        boolean signInDone = false;
        String option;

        while (signInDone == false) {
            SignInMenuPrint();
            option = input.next();

            if (option.trim().equals("0")) {
                userName = signInUsername(input);
            } else if (option.trim().equals("1")) {
                pw = signInPW(input);
            }

            if (!userName.equals("") && !pw.equals("")) {
                System.out.println("Welcome, " + userName + ".");
                signInDone = true;
                //runner.currentActiveUser;
            }


        }
    }
}
