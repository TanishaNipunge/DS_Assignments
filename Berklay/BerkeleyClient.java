import java.io.*;
import java.net.*;
import java.util.*;

public class BerkeleyClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 5000);

        BufferedReader userInput = new BufferedReader(
                new InputStreamReader(System.in));

        System.out.print("Enter local time: ");
        int localTime = Integer.parseInt(userInput.readLine());

        // Send time to server
        PrintWriter pw = new PrintWriter(s.getOutputStream(), true);
        pw.println(localTime);

        // Receive offset
        BufferedReader br = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
        int offset = Integer.parseInt(br.readLine());

        // Adjust clock
        int newTime = localTime + offset;

        System.out.println("Adjusted Time: " + newTime);

        s.close();
    }
}