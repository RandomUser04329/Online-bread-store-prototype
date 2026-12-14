import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Doughlicious Sourdough bread store");
        Boolean program = false;
        runner p = new runner();

        while (program == false) {
            try {
                program = p.mainMenu(input);
            }
            catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println(e.getMessage());
                }
            }
        }

        

    }
    
}