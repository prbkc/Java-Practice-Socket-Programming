package practice.SocketProgramming;

import java.net.*;


public class UDPClient2 {
	public static void main(String[] args) throws Exception
	{
		DatagramSocket socket = new DatagramSocket(8000);
		System.out.println("Server started.");
		
		byte[] receiveBuffer = new byte[1];
		
		DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
		
		socket.receive(receivePacket);
		
		char letterFromServer = (char)receivePacket.getData()[0];
		
		System.out.println("Server sent: " + letterFromServer);
		
		socket.close();
		
	}

}
