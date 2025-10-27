/**
 * ---------------------------------------------------------------
 * File: Client.java
 * Author: Jake Balula
 * Course: CS451
 * Date: 10/20
 * Description:
 * This program simulates the server/client side of a basic chat
 * system using the client-server model. Both processes run in
 * separate windows and exchange messages until both enter "bye".
 * ---------------------------------------------------------------
 */
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
  public static final String serverAddress = "127.0.0.1"; // Server location
  public static final int port = 8080; //Port number for the server

  public static void main(String[] args){
    Scanner scan = new Scanner(System.in);

    try (Socket socket = new Socket(serverAddress, port)){
      System.out.println("connected to server");

      //Set up input output streams for communication
      BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

      //Receive server's name
      String serverName = input.readLine();
      //Ask for clients name
      System.out.print("Enter your name (client): ");
      String clientName = scan.nextLine();
      out.println(clientName);
      System.out.println("Chat started with " + serverName);

      boolean clientEnd = false;
      boolean serverEnd = false;

      //loop runs until both say bye
      while(true){
        //client sends message
        System.out.print(clientName + ": ");
        String clientText = scan.nextLine();
        out.println(clientText);

        if (clientText.equals("bye")){
          clientEnd = true;
        }

        //Receive and print servers response
        String serverText = input.readLine();
        if (serverText == null) break;
        System.out.println(serverName + ": " + serverText);

        if (serverText.equalsIgnoreCase("bye")){
          serverEnd = true;
        }

        //If both say bye, end loop
        if (clientEnd && serverEnd){
          System.out.println("Both said bye, server shutting down");
          break;
        }
      }
      input.close();
      out.close();
      scan.close();
    }
    catch (IOException e) {
      System.out.println("Error: " + e.getMessage());
    }
  }
}
