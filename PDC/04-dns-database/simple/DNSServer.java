import java.net.*;
import java.io.*;
import java.sql.*;

class DNSServer {
    public static void main(String args[]) throws Exception {
        int port = Integer.parseInt(args[0]);
        String table = args[1];

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/dns", "root", ""
        );

        ServerSocket ss = new ServerSocket(port);
        System.out.println("DNS Server running on port " + port);

        while (true) {
            Socket s = ss.accept();

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream())
            );
            PrintStream out = new PrintStream(s.getOutputStream());

            String domain = in.readLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT ip FROM " + table + " WHERE domain = ?"
            );
            ps.setString(1, domain);

            ResultSet rs = ps.executeQuery();

            if (rs.next())
                out.println(rs.getString("ip"));
            else
                out.println("Domain not found");

            s.close();
        }
    }
}
