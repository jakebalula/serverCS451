import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server{
  public static void main(String[] args) throws IOException {
    Scanner scan = new Scanner(System.in);

    try(ServerSocket server = new ServerSocket(8080)) {
      System.out.println("Server started waiting for client");
      Socket client = server.accept();
      System.out.println("Client connected");

      BufferedReader input = new BufferedReader(new InputStreamReader(client.getInputStream()));
      PrintWriter out = new PrintWriter(client.getOutputStream());

      System.out.print("Enter your name (server): ");
      String serverName = scan.nextLine();
      String clientName = input.readLine();
      System.out.println(clientName + " is now on the server");

      boolean clientEnd = false;
      boolean serverEnd = false;

      while(true){
        String clientText = input.readLine();
        if (clientText == null) break;
        System.out.println(clientName + ": " + clientText);

        if (clientText.equals("bye")){
          clientEnd = true;
        }

        System.out.print(serverName + ": ");
        String serverText = scan.nextLine();
        out.println(serverText);

        if (serverText.equals("bye")){
          serverEnd = true;
        }

        if (clientEnd && serverEnd){
          System.out.println("Both said bye, server shutting down");
          break;
        }
      }
      client.close();
    }
    catch (IOException e){
      System.out.println("Error: " + e.getMessage());
    }
    scan.close();
  }
}
