import java.io.*;

public class MethodRunner {
    
    public MethodRunner() {}

    protected Boolean checkInputByLine() {

        return false;
    }

    protected UserInfo CheckFileForLogins() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(new File("Login-info.txt")));

        while (br.ready()) { 
            String fileLine = br.readLine();
            int colonIndex = fileLine.indexOf(":");
            String fixedLine = fileLine.substring(colonIndex + 1);
            String[] lineTokens = fixedLine.trim().split(",");
            System.out.println(lineTokens[0]);
            
            if (lineTokens[0].trim().equals("Customer")) {
                System.out.println("IS A CUSTOMER");

                return new Customer(lineTokens[1].trim(), lineTokens[2].trim(), lineTokens[3].trim(), lineTokens[4].trim(), lineTokens[5].trim());
            }
        }

        return new Customer("", "", "", "", "");
    }

}