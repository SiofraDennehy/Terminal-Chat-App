# Terminal-Chat-App

A **terminal-based chat application** developed in Java that allows multiple clients to connect and chat in real time through a server using TCP sockets. The application supports color-coded messages and timestamps for a better chat experience.

## Features:
- Real-time chat over TCP (localhost)
- Multi-client chat using multithreading for simultaneous support
- Color-coded terminal interface for improved readability
- Auto-clears screen on join for a clean chat experience
- Timestamped messages
- Graceful client exit with \q


---

## Technologies Used:
- Java Sockets
- Java Threads
- ANSI escape codes for terminal colouring
- Java I/O using BufferedReader, BufferedWriter, Scanner

---

## Requirements:
- Java JDK 8 or higher

---

## How to Run:

1. Clone this repository
2. Compile the programme with "javac ChatServer2.java ChatClient2.java"
3. Run Server with "java ChatServer2.java"
   - This will prompt you for a port number. e.g. 1234
   - *Remember it for the Client Connections*
4. Start Client Server with "java ChatClient2.java"
   - This will prompt you for your name and then the port number. e.g. Hallie, 1234
   - To add more clients, open a new terminal for each and run ChatClient2 in each
   - Ensure that you use the same port number for all connections as ChatServer2.
  
---
## Example Output:

### For ChatServer2.java:

<img width="545" height="141" alt="Server_example" src="https://github.com/user-attachments/assets/f3dfcfa8-d98d-4a91-b630-67f046456b0c" />



### For ChatClient2.java:
#### Client 1:
  <img width="577" height="267" alt="Client1_Example" src="https://github.com/user-attachments/assets/2705548f-1880-40ce-afe1-6d708cd46ab7" />

    
#### Client 2:
  <img width="527" height="293" alt="Client2_Example" src="https://github.com/user-attachments/assets/0635ae22-9b54-412c-ae8b-0ce569e723c8" />

#### Disconnecting:
<img width="532" height="273" alt="Disconnecting_Example" src="https://github.com/user-attachments/assets/eff31785-c7ba-4689-8b85-affffaa167ea" />






