package practice.SocketProgramming;
import java.io.*;
import java.net.*;
import java.util.*;


public class TCPClient1 {
	public static void main(String[] args) throws IOException
	{
		Scanner scanner = new Scanner(System.in);
		Socket socket = new Socket("localhost", 5000);
		
		DataInputStream dis = new DataInputStream(socket.getInputStream());
		DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
		
		System.out.print("Enter the first number: ");
		
		
	
		int num1 = scanner.nextInt();
		scanner.nextLine();
		System.out.print("Enter the second number: ");
		int num2 = scanner.nextInt();
		dos.writeInt(num1);
		dos.writeInt(num2);
		System.out.println("Numbers Sent: "+ num1 + ", " + num2 );
		int sum = dis.readInt();
		
		System.out.println("server sent: " + sum);
		socket.close();
		System.out.println("Connection closed.");
		
	}
}
