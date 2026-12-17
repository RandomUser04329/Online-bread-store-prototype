import java.util.*;

public class SignIn {
    private static String userName = "";
    private static String pw = ""; 
    private static String dob = "";

    private static boolean setCurrentUserProfile(String username, String password) throws Exception {
        ArrayList<UserData> tempList = runner.getUserList();
        boolean userfound = false;

        for (int i = 0; i < tempList.size(); i++) {
            if (tempList.get(i).getUserName().equals(username)) {
                if (tempList.get(i).getUserpassword().equals(password)) {
                    if (tempList.get(i).getUserType().equals("Customer")) {
                        Customer c = new Customer(username, password, "name", "lastname", "00/00/0000");
                        runner.setCurrentActiveUser(c);
                        userfound = true;
                        break;
                    }
                    else {
                        throw new Exception("Owner account.");
                    }
                }
            }

        }

        return userfound;
    }

    private static String signInUsername(Scanner input) throws Exception {
        ArrayList<UserData> tempList = runner.getUserList();
        String userN = "";

        System.out.print("Enter your username: ");
        userN = input.next();
    
        return userN;
    }   

    private static String signInPW(Scanner input) throws Exception{
        ArrayList<UserData> tempList = runner.getUserList();
        String userPW = "";

        System.out.print("Enter your Password: ");
        userPW = input.next();
        
        return userPW;
    }


    public static void SignInMenu(Scanner input) throws Exception {
        boolean signInDone = false;

        while (signInDone == false) {
            userName = signInUsername(input);
            pw = signInPW(input);
            
            if (!userName.equals("") && !pw.equals("")) {
                signInDone = true;
                boolean userFound = setCurrentUserProfile(userName, pw);

                if (userFound == true) {
                    break;
                }
                else {
                    throw new Exception("Credentials did not match any users in the database. Try again.");
                }
            }


        }
    }
}
