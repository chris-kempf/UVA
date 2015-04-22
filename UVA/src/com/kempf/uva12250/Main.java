package com.kempf.uva12250;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

class Main {
	private static Map<String, String> helloToLan;

	static {
		helloToLan = new HashMap<String, String>();
		helloToLan.put( "HELLO", "ENGLISH" );
		helloToLan.put( "HOLA", "SPANISH" );
		helloToLan.put( "HALLO", "GERMAN" );
		helloToLan.put( "BONJOUR", "FRENCH" );
		helloToLan.put( "CIAO", "ITALIAN" );
		helloToLan.put( "ZDRAVSTVUJTE", "RUSSIAN" );
	}

	void solve() throws IOException {
		String input;
		int caseId = 1;

		while ( ( input = Main.readln().trim() ) != null ) {
			if ( input.equals( "#" ) ) {
				break;
			}

			String lan = helloToLan.get( input );
			if ( lan == null ) {
				lan = "UNKNOWN";
			}

			System.out.println( String.format( "Case %d: %s", caseId, lan ) );
			++caseId;
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
