import java.util.*;

public class SignIn {
    private static String userName = "";
    private static String pw = ""; 
    private static String dob = "";

    private static void signInUsername(Scanner input) throws Exception {
        String userN = "";

        while (userN.equals("")) {
            System.out.print("Enter your username: ");
            userN = input.next();
            
            ArrayList<UserData> tempList = runner.getUserList();
            for (int i = 0; i < tempList.size(); i++) {
                //System.out.println(tempList.get(i).getUserName().toLowerCase());

                if (tempList.get(i).getUserName().trim().equalsIgnoreCase(userN)) {
                    throw new Exception("Username is not available.");
                }
                else {
                    if (i == tempList.size() - 1){
                        userName = userN;
                        break;
                    }
                }
            }

        }
    }   

    private static String signInPW(Scanner input) {
        String userPW = "";

        return userPW;
    }



    private static String[] SignInMenuPrint() {
        String[] signInPrint = {"Username", "Password", "Date of Birth"};

        for (int i = 0; i < signInPrint.length; i++) {
            if (userName.equals("") && pw.equals("") && dob.equals("")) {
                System.out.println(i + ": " + signInPrint[i]);
            }
            else if (!userName.equals("")) {
                if (signInPrint[i].equals("Username")) {
                    System.out.println(i + ": " + signInPrint[i] + "(" + userName + ")");
                }
                else {
                    System.out.println(i + ": " + signInPrint[i]);
                }
            }
            else if (!pw.equals("")) {
                if (signInPrint[i].equals("Password")) {
                    System.out.print(i + ": " + signInPrint[i] + "(");

                    for (int j = 0; j < pw.length(); j++) {
                        System.out.print("*");
                    }

                    System.out.println(")");
                }
                else {
                    System.out.println(i + ": " + signInPrint[i]);
                }
            }
            
            
        }

        System.out.print("Enter the # of either options: ");

        return signInPrint;
    }

    public static boolean SignInMenu(Scanner input) throws Exception {
        boolean signInDone = false;

        while(signInDone == false) {
            String[] print = SignInMenuPrint();
            String option = input.next();

            for (int i = 0; i < print.length; i++) {
                if (option.trim().equals("0")) {
                    signInUsername(input);
                } else if (option.trim().equals("1")) {
                    signInPW(input);
                } 
            }
        }


        return signInDone;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            boolean v = SignInMenu(input);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
