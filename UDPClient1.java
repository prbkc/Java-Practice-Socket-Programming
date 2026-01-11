package practice.SocketProgramming;

import java.io.*;
import java.net.*;


public class UDPClient1 {
	public static void main(String[] args) throws Exception
	{
		BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("Enter a character: ");
		char inputLetter = (char) keyboard.read(); //keyboard.read() returns an int so we need to cast it to char.
		byte[] sendBuffer;
		
		DatagramSocket socket = new DatagramSocket();
		
		
		
		 //Send requiredLetter to Server
		InetAddress serverAddress = InetAddress.getByName("localhost");
		int serverPort = 5000;
		sendBuffer = new byte[] {(byte)inputLetter};
		
		DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, serverPort);
		socket.send(sendPacket);
		System.out.println("Letter sent to Server to be processed: " + inputLetter);
		
		socket.close();
		System.out.println("Client 1 socket is closed.");
	}

}
