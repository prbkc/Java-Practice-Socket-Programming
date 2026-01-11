package practice.SocketProgramming;

import java.net.*;

public class IPExample {
	public static void main(String[] args) throws UnknownHostException
	{
		InetAddress ip = InetAddress.getByName("www.google.com");
		System.out.println("Host name: " + ip.getHostName());
		System.out.println("Host address: " + ip.getHostAddress());
		
		
		
	}
}
