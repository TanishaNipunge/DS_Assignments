import java.io.*;
import java.net.*;
import java.util.*;

public class BerkeleyServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server started...");

        List<Socket> clients = new ArrayList<>();
        List<Integer> times = new ArrayList<>();

        // Accept 3 clients
        for (int i = 0; i < 3; i++) {
            Socket s = ss.accept();
            clients.add(s);
            System.out.println("Client connected");
        }

        // Step 1: Receive time from clients
        for (Socket s : clients) {
            BufferedReader br = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));
            int time = Integer.parseInt(br.readLine());
            times.add(time);
        }

        // Step 2: Calculate average time
        int sum = 0;
        for (int t : times) sum += t;
        int avg = sum / times.size();

        System.out.println("Average Time: " + avg);

        // Step 3: Send offset to clients
        for (int i = 0; i < clients.size(); i++) {
            Socket s = clients.get(i);
            PrintWriter pw = new PrintWriter(s.getOutputStream(), true);

            int offset = avg - times.get(i);
            pw.println(offset);
        }

        ss.close();
    }
}