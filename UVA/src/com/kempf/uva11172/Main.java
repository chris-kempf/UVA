package com.kempf.uva11172;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;

		int t = Integer.parseInt( readNextNonEmptyLine().trim() );
		for ( int i = 0; i < t; ++i ) {
			data = new StringTokenizer( readNextNonEmptyLine() );

			int a = Integer.parseInt( data.nextToken() );
			int b = Integer.parseInt( data.nextToken() );

			if ( a < b ) {
				System.out.println( "<" );
			} else if ( a > b ) {
				System.out.println( ">" );
			} else {
				System.out.println( "=" );
			}
		}
	}

	private String readNextNonEmptyLine() throws IOException {
		String input = Main.readln();

		while ( input.trim().isEmpty() ) {
			input = Main.readln();
		}

		return input;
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
