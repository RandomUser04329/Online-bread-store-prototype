import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Doughlicious Sourdough bread store");
        Boolean program = false;

        while (program == false) {
            try {
                program = runner.mainMenu(input);
            }
            catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println(e.getMessage());
                }
            }
        }

        

    }
    
}