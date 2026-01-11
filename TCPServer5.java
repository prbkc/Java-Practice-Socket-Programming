package practice.SocketProgramming;

import java.io.*;
import java.net.*;

public class TCPServer5 {
	public static int factorial(int num)
	{
		if (num == 0 )
			return 1;
		return num * factorial(num-1);
	}
	public static void main(String[] args) throws IOException
	{
		ServerSocket serverSocket = new ServerSocket(5000);
		System.out.println("Server started. Waiting for a connection...");
		
		Socket socket = serverSocket.accept();
		System.out.println("Client is connected.");
		
		DataInputStream dis = new DataInputStream(socket.getInputStream());
		DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
		
		int num = dis.readInt();
		System.out.println("Client: " + num);
		
		int fact = factorial(num);
		dos.writeInt(fact);
		
		socket.close();
		serverSocket.close();
		
	}

}
