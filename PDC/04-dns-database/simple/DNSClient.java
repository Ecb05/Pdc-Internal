import java.net.*;
import java.io.*;

class DNSClient {
    public static void main(String args[]) throws Exception {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        System.out.print("Enter domain: ");
        String domain = br.readLine();

        int port;

        if (domain.equals("google.com"))
            port = 5001;
        else if (domain.equals("yahoo.com"))
            port = 5002;
        else if (domain.equals("amazon.com"))
            port = 5003;
        else {
            System.out.println("Domain not configured");
            return;
        }

        Socket s = new Socket("localhost", port);

        PrintStream out = new PrintStream(s.getOutputStream());
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream())
        );

        out.println(domain);
        System.out.println("IP Address: " + in.readLine());

        s.close();
    }
}
