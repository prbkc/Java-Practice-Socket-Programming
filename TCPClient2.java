package practice.SocketProgramming;

import java.io.*;
import java.net.*;
import java.util.*;

public class TCPClient2 {
	public static void main(String[] args) throws IOException
	{
		Socket socket = new Socket("localhost", 5000);
		
		BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
		
		out.println("Hello From Client!");
		String response = in.readLine();
		System.out.println("Server says: " + response);
		
		socket.close();
		System.out.println("Connection closed");
	}

}
