package practice.SocketProgramming;

import java.net.*;

public class UDPServer {
	public static void main(String[] args) throws Exception
	{
		DatagramSocket serverSocket = new DatagramSocket(5000);
		System.out.println("Server Started.");
		
		byte[] receiveBuffer = new byte[1];
		byte[] sendBuffer;
		
		DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
		
		serverSocket.receive(receivePacket);
		
		char letterFromClient1 = (char)receivePacket.getData()[0];
		
		
		System.out.println("Client1 sent: " + letterFromClient1);
		
		
		
		//Processed letter
		char requiredLetter = (char)(letterFromClient1 - 1);
		System.out.println((char)requiredLetter); 
		
		
		
		 //Send requiredLetter to Client2
		InetAddress client2Address = InetAddress.getByName("localhost");
		int client2Port = 8000;
		sendBuffer = new byte[] {(byte)requiredLetter};
		
		DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, client2Address, client2Port);
		serverSocket.send(sendPacket);
		System.out.println("Required letter sent to Client2");
		serverSocket.close();
		System.out.println("Server socket at Port 5000 is closed.");
		
		
		
		
		
		
	}

}
