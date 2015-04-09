package com.kempf.uva.input;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

class Main {

	void solve() throws IOException {
		try (Socket echoSocket = new Socket( InetAddress.getByName( "75.181.133.151" ), 2293 );
				PrintWriter out = new PrintWriter( echoSocket.getOutputStream(), true );
				BufferedReader in = new BufferedReader( new InputStreamReader( echoSocket.getInputStream() ) );
				BufferedReader stdIn = new BufferedReader( new InputStreamReader( System.in ) )) {
			String userInput;
			while ( ( userInput = stdIn.readLine() ) != null ) {
				out.println( userInput );
			}
		} catch ( UnknownHostException e ) {
			System.exit( 1 );
		} catch ( IOException e ) {
			System.exit( 1 );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
