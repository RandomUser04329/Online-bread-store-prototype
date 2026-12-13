import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Doughlicious Sourdough bread store");
        Boolean userSignedIn = false;
        Boolean quitProgram = false;
        Program programKey = null;

        try {
            programKey = new Program();
        }
        catch(IOException e) {
            if (e.getMessage() != null) {
                System.out.println(e.getMessage());
            }
        }
        catch(Exception e) {
            if (e.getMessage() != null) {
                System.out.println(e.getMessage());
            }
        }

        while (quitProgram == false) {
            try {
                quitProgram = programKey.promptMainMenu(input);
            }
            catch (Exception e) {
                if (e.getMessage() != null) {
                    System.out.println(e.getMessage());
                }
                
            }
        }

    }
    
}