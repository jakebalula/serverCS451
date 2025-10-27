/**
 * ---------------------------------------------------------------
 * File: Server.java
 * Author: Jake Balula
 * Course: CS451
 * Date: 10/16
 * Description:
 * This program simulates the server/client side of a basic chat
 * system using the client-server model. Both processes run in
 * separate windows and exchange messages until both enter "bye".
 * ---------------------------------------------------------------
 */
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Server{
  public static void main(String[] args){
    Scanner scan = new Scanner(System.in);

    try(ServerSocket server = new ServerSocket(8080)) {
      System.out.println("Server started waiting for client");

      //Accept a connection from client
      Socket socket = server.accept();
      System.out.println("Client connected");

      //Set up input and output streams for communication
      BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

      //Ask for the servers name
      System.out.print("Enter your name (server): ");
      String serverName = scan.nextLine();
      out.println(serverName); //Sends name to client

      //Receive client's name
      String clientName = input.readLine();
      System.out.println(clientName + " is now on the server");

      boolean clientEnd = false;
      boolean serverEnd = false;

      //Loop runs until both say bye
      while(true){
        //Wait for message from client
        String clientText = input.readLine();
        if (clientText == null) break;
        System.out.println(clientName + ": " + clientText);

        if (clientText.equals("bye")){
          clientEnd = true;
        }

        //Both say bye, exit the loop
        if (clientEnd && serverEnd) {
          System.out.println("Both said bye, server shutting down");
          break;
        }

        // Server sends a response only if it hasn't said bye yet
        if (!serverEnd) {
          System.out.print(serverName + ": ");
          String serverText = scan.nextLine();
          out.println(serverText);

          if (serverText.equalsIgnoreCase("bye")){
            serverEnd = true;
          }
        }
      }
      input.close();
      out.close();
      socket.close();
      scan.close();
    }
    catch (IOException e){
      System.out.println("Error: " + e.getMessage());
    }
  }
}
