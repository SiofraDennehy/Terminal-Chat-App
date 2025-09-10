package networkingProject.atu.ie;

import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ChatClient2 {
	
	//ANSI escape codes for colour coding the terminal output
    public static final String RESET = "\033[0m";
    public static final String GREEN = "\033[32m";
    public static final String CYAN = "\033[36m";
    public static final String YELLOW = "\033[33m";
    public static final String RED = "\033[31m";
	

    public static void main(String[] args) {
    	
    	//try-catch for error handling 
        try (Scanner scanner = new Scanner(System.in)) {
        	//Buffered reader to read port number and name input from user
			BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

			try {
				//Colour coded wording for easy readability
			    System.out.print(YELLOW +"Enter your name: " + RESET);
			    //Takes first user input as name
			    String name = reader.readLine();

			    System.out.print(YELLOW + "Enter port to connect to: " + RESET);
			   //takes second prompt's input as port number
			    int port = Integer.parseInt(reader.readLine());

			    //Connects to server on localhost using specified port number
			    Socket socket = new Socket("localhost", port);

			    //new BufferedReader for input
			    //and BufferedWriter for output 
			    //of chat messages between users
			    BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
			    BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));

			    // Sends name 
			    writer.write(name + "\n");
			    //flush to ensure name is sent immediately
			    writer.flush();
			    
			    // Clears screen on join for easy readability
	            System.out.print("\033[H\033[2J");
	            //Flush console to clear screen
	            System.out.flush();

	            System.out.println(GREEN + "Connected to chat. Type '\\q' to quit." + RESET);
			

			    //Starts a new thread to listen for messages from the server
			    //to allow sending and receiving messages simultaneously
	            new Thread(() -> {
			        try {
			            String serverMessage;
			            //keeps reading messages from server
			            while ((serverMessage = input.readLine()) != null) {
			                //System.out.println(serverMessage);
			            	
			            	//Does not reprint user message in their own terminal
			            	//to avoid duplication and
			            	//for easy following of message time-line
			            	if (serverMessage.contains(name + ":")) {
			                     continue;
			                }
			            	//adds a time-stamp to each message for tracking
			            	String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
	                        System.out.print("\r" + YELLOW +"[" + timestamp + "] " + RESET + serverMessage + "\n");
	                        System.out.print(YELLOW + "You: " + RESET); 
	                        // Restores input prompt

			            }
			        } catch (IOException e) {
			        	//prints disconnected message if error occurs
			            System.out.println(RED + "Disconnected from server." + RESET);
			        }
			    }).start();

			    // Main thread handles sending messages
			    String msg;
			    System.out.print(YELLOW + "You: " + RESET);
			    //while loop to keep reading input and sending output to server
			    while ((msg = scanner.nextLine()) != null) {
			    	//sends message and flushes writer to ensure its sent
			        writer.write(msg + "\n");
			        writer.flush();
			        //quits when user inputs "\q" in terminal
			        if (msg.equals("\\q")) {
			            break;
			        }
			        System.out.print(YELLOW + "You: " + RESET); 
			        //Keeps prompt visible for user
			    }
			    
			    //when user quits, close connection
			    socket.close();
			    System.out.println(RED + "You left the chat." + RESET);

			} catch (IOException e) {
				//catches input output exceptions during connection or while messaging
			    e.printStackTrace();
			}
		} catch (NumberFormatException e) {
			//error catch for invalid number format
			e.printStackTrace();
		}
    
}}
