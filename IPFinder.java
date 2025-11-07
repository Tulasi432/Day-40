package com.codegnan.sockets;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPFinder {

	public static void main(String[] args) throws IOException {
			//throws UnknownHostException {
		//InetAddress address=InetAddress.getLocalHost();
		//System.out.println("Ip Address:"+address.getHostAddress());//
		 
		String name;
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Host Name");
		name=br.readLine();
		try {
			InetAddress addr=InetAddress.getByName(name);
			System.out.println("Ip of Host :"+addr);
		}catch (UnknownHostException e) {
			e.printStackTrace();
		}

		
		
	


		}

}