import java.util.Scanner;

public class SignIn {
    private static String userName = "";
    private static String pw = ""; 
    private static String dob = "";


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

    public static boolean SignInMenu(Scanner input) {
        boolean signInDone = false;

        while(signInDone == false) {
            SignInMenuPrint();

            String option = input.next();
        }


        return signInDone;
    }
}
