import java.util.*;

public class SignIn {
    private static String userName = "";
    private static String pw = ""; 
    private static String dob = "";

    private static String signInUsername(Scanner input) throws Exception {
        String userN = "";
        while (userN.equals("")) {
            System.out.print("Enter your username: ");
            userN = input.next();
            
            ArrayList<UserData> tempList = runner.getUserList();
            for (int i = 0; i < tempList.size(); i++) {
                if (tempList.get(i).getUserName().trim().equalsIgnoreCase(userN)) {
                    throw new Exception("Username is not available.");
                }
            }

        }

        return userN;
    }   



    private static void SignInMenuPrint() {
        String[] signInPrint = {"Username", "Password"};

        for (int i = 0; i < signInPrint.length; i++ ) {
            if (!userName.equals("")) {
                continue;
            }
            else if (!pw.equals("")) {
                continue;
            }

            System.out.println((i + 1) + ": " + signInPrint[i]);

            if (i == signInPrint.length - 1) {
                System.out.println("New customer? Enter 3 to create a new account");
            }
        }

        System.out.print("Enter the # of either options: ");
    }

    public static boolean SignInMenu(Scanner input) throws Exception {
        boolean signInDone = false;

        while(signInDone == false) {
            SignInMenuPrint();
            String option = input.next();

            if (option.trim().equals("1") && userName.equals("")) {
                signInUsername(input);
            }
        }


        return signInDone;
    }
}
