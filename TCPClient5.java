package practice.SocketProgramming;

import java.io.*;
import java.net.*;
import java.util.*;

public class TCPClient5 {
	public static void main(String[] args) throws IOException
	{
		Scanner scanner = new Scanner(System.in);
		Socket socket  = new Socket("localhost", 5000);
		
		DataInputStream dis = new DataInputStream(socket.getInputStream());
		DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
		
		
		System.out.println("Enter number: ");
		int num = scanner.nextInt();
		scanner.nextLine();
		
		
		dos.writeInt(num);
		
		int fact = dis.readInt();
		System.out.println("Server returns: " + fact);
		
		socket.close();
		
		
		
	}

}
