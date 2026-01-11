package practice.SocketProgramming;

import java.io.*;
import java.net.*;


public class TCPClient4 {
	public static void main(String[] args) throws IOException
	{
		Socket socket = new Socket("localhost", 5000);
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
		
		
		String reply;
		while(true)
		{
//			send message
			System.out.print("You: ");
			String message = keyboard.readLine();
			out.println(message);
			if (message.equalsIgnoreCase("exit"))
			{
				break;
			}
			
			
//			receive reply
			reply = in.readLine();
			
			if ( reply == null ||reply.equalsIgnoreCase("exit"))
			{
				System.out.println("Server disconnected");
				break;
			}
			System.out.println("Server: " + reply);
			
		}
		
		socket.close();
		
		
	}

}
