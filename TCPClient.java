package practice.SocketProgramming;

import java.io.*;
import java.net.*;

public class TCPClient {
	public static void main(String[] args) throws IOException
	{
		Socket socket = new Socket("localhost", 5001);
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		
		out.println("Hello from client");
		String reply = in.readLine();
		System.out.println("Server says:" + reply);
		
		socket.close();
		
	}
}
