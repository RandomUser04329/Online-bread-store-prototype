import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Doughlicious Sourdough bread store");
        Boolean program = false;

        while (program == false) {
            try {
                runner.fillListWithLogins();
                program = runner.mainMenu(input);
            }
            catch (IOException e) {
                System.out.println(e.getMessage());
            }
            catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println(e.getMessage());
                }
            }
        }

        

    }
    
}