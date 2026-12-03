# Simple DNS Using Three Database-Backed Servers

## Concept

This is the easiest client-server simulation of DNS in this repository.

- The client accepts a domain name.
- It selects one of three DNS servers using the domain name.
- Each server listens on its own TCP port and queries its own MySQL table.
- The server returns the matching IP address to the client.

This is a simplified DNS demonstration, not a complete hierarchical DNS resolver.

## Files

- `DNSClient.java` — accepts a domain, selects a server and displays its response.
- `DNSServer.java` — reusable server program; run three instances with different ports and table names.
- `dns.sql` — creates the database and three tables with sample records.

## Database

Database: `dns`

| Table | Domain | Sample IP |
|---|---|---|
| google | google.com | 142.250.1.1 |
| yahoo | yahoo.com | 98.137.11.1 |
| amazon | amazon.com | 205.251.242.103 |

The JDBC URL assumes MySQL runs on port 3306 with username `root` and an empty password. Change the connection details in `DNSServer.java` if your setup differs.

## Compile

Make sure MySQL Connector/J is available on the classpath.

Linux/macOS:
```bash
javac -cp .:mysql-connector-j.jar DNSServer.java DNSClient.java
```

Windows:
```powershell
javac -cp ".;mysql-connector-j.jar" DNSServer.java DNSClient.java
```

## Run

First load the database:

```bash
mysql -u root < dns.sql
```

Start one server in each of three terminals.

Terminal 1:
```bash
java -cp .:mysql-connector-j.jar DNSServer 5001 google
```

Terminal 2:
```bash
java -cp .:mysql-connector-j.jar DNSServer 5002 yahoo
```

Terminal 3:
```bash
java -cp .:mysql-connector-j.jar DNSServer 5003 amazon
```

Start the client in a fourth terminal:

```bash
java DNSClient
```

Enter one of:
- `google.com`
- `yahoo.com`
- `amazon.com`

Example output:
```text
Enter domain: google.com
IP Address: 142.250.1.1
```

## Core logic to remember

1. `ServerSocket` starts a server.
2. `accept()` waits for a client.
3. `readLine()` receives the requested domain.
4. JDBC `PreparedStatement` searches the server's table.
5. `println()` sends the IP address back.

The client chooses the server; the server queries its database and returns the IP.
