package networkingProject.atu.ie;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatServer2 {

	//ANSI escape codes for colour coding the terminal output
    public static final String RESET = "\033[0m";
    public static final String GREEN = "\033[32m";
    public static final String CYAN = "\033[36m";
    public static final String YELLOW = "\033[33m";
    public static final String RED = "\033[31m";
	
	

	//Creates list to hold current users
    //CopyOnWriteArrayList to be thread safe
    private static final List<ClientHandler> clients = new CopyOnWriteArrayList<>();

    public static void main(String[] args) throws IOException {
    	//Creates BufferedReader to read port number from user
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Please enter the port number you would like to create a server on: ");
        int PORT = Integer.parseInt(reader.readLine());

        //Creates ServerSocket to listen for new connection requests
        try (ServerSocket server = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT + ". Waiting for clients...");

            //Stays open until application is closed
            //to accept new connection requests and start a handler thread
            //for each one
            while (true) {
                Socket socket = server.accept();
                ClientHandler handler = new ClientHandler(socket);
                clients.add(handler);
                handler.start();
            }
        //catches input output errors for server
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    static class ClientHandler extends Thread {
    
        private Socket socket;
        private BufferedReader input;
        private BufferedWriter output;
        private String clientName;

        //Handles each users input and output 
        //for sending and receiving messages
        public ClientHandler(Socket socket) {
            this.socket = socket;
            try {
                input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                output = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            } catch (IOException e) {
                System.err.println("Error setting up streams: " + e.getMessage());
            }
        }

        //Overrides the run method from threads
        @Override
        public void run() {
            try {
            	//Takes input as client name and sends it to the other users
                clientName = input.readLine();
                broadcast(clientName + " has joined the chat.");

                //Sends a welcome message to new connection and flushes stream
                output.write("Hello " + clientName + ", welcome to the chat!\nType '\\q' to quit.\n");
                output.flush();

                String message;
                while ((message = input.readLine()) != null) {
                	//Disconnects user if they input "\q"
                    if (message.equals("\\q")) {
                        break;
                    }
                    //broadcasts each message to the other chat users
                    //this message also broadcasts to the originating user
                    //but it is ignored in the terminal by ChatClient.java
                    broadcast(YELLOW + clientName + ": " + RESET + message);
                }

            } catch (IOException e) {
                System.err.println("Connection lost with " + clientName);
            } finally {
                try {
                	//closes resources when the user disconnects
                    if (input != null) input.close();
                    if (output != null) output.close();
                    if (socket != null) socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                //Remove user from list of current users
                clients.remove(this);
                //Tells other users who has disconnected
                broadcast(clientName + " has left the chat.");
            }
        }

        private void broadcast(String message) {
        	//For each current user
            for (ClientHandler client : clients) {
                try {
                	//send their message and flush writer
                    client.output.write(message + "\n");
                    client.output.flush();
                } catch (IOException e) {
                    System.err.println("Failed to send message to " + client.clientName);
                }
            }
        }
    }
}



