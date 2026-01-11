package practice.SocketProgramming;

import java.io.*;
import java.net.*;

public class TCPServer1 {
	public static void main(String[] args) throws IOException
	{
		
//		Write a TCP client-server program where:The client sends two integers. The server returns their sum.
		ServerSocket serverSocket = new ServerSocket(5000);
		System.out.println("Server started. Waiting for client...");
		
		Socket socket = serverSocket.accept();
		System.out.println("Client connected.");
		
		DataInputStream dis = new DataInputStream(socket.getInputStream());
		
		DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
		
		int num1 = dis.readInt();
		int num2 = dis.readInt();
		System.out.println("numbers are : " + num1 + ", " + num2);
		int sum = num1 + num2;
		dos.writeInt(sum);
		System.out.println("Sum sent: " + sum);
		
		socket.close();
		serverSocket.close();
		System.out.println("Connection closed.");
		
		
	}

}
