package practice.SocketProgramming;

import java.io.*;
import java.net.*;

public class TCPServer4 {
	public static void main(String[] args) throws IOException
	{
//		Write a TCP-based chat program where the client and server can exchange multiple messages.
		ServerSocket serverSocket = new ServerSocket(5000);
		
		Socket socket = serverSocket.accept();
		System.out.println("Client is connected.");
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
		
		
		
//		receive message
		String message;
		while(true)
		{
			message = in.readLine();
			
			if ((message == null) || (message.equalsIgnoreCase("exit")))
			{
				System.out.println("Client Disconnected.");
				break;
				
			}
			System.out.println("Client: " + message);
		
		
			
			//send message
		System.out.print("You: ");
		String reply = keyboard.readLine();
		out.println(reply);
		if(reply.equalsIgnoreCase("exit") )
		{
			break;
		}
		}
		
		socket.close();
		serverSocket.close();
	}
	}
		
		
		
		
		

		


