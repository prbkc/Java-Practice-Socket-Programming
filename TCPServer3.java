package practice.SocketProgramming;

import java.io.*;
import java.net.*;


public class TCPServer3 {
	
	public static void main(String[] args) throws IOException
	{
//		Write a TCP program where:The client sends a string.The server returns the reversed string.
		
		ServerSocket serverSocket = new ServerSocket(5000);
		System.out.println("Server started. Server is listening....");
		
		Socket socket = serverSocket.accept();
		System.out.println("Client is connected to server.");
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		
		String clientReq = in.readLine();
		
		System.out.println("Client says: " + clientReq);
		
		String upperResponse = new StringBuilder(clientReq).reverse().toString();
		
		out.println(upperResponse);
		
		System.out.println("Response given.");
		socket.close();
		serverSocket.close();
		System.out.println("Connection closed.");
		
		
		
		
		
		
		
	}

}
