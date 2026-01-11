package practice.SocketProgramming;

import java.net.*;
import java.io.*;

public class TCPServer {
	public static void main(String[] args) throws IOException
	{
		ServerSocket serverSocket = new ServerSocket(5001);
		System.out.println("Server started. Waiting for client to connect...");
		
		Socket socket = serverSocket.accept();
		System.out.println("Client connected.");
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		
		String request = in.readLine();
		System.out.println("Client says: " + request);
		
		out.println("Hello from server!");
		
		socket.close();
		serverSocket.close();
		
		
		
		
	}
}
