package com.kempf.uva11799;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;
		int numRaces = Integer.parseInt( Main.readln() );

		for ( int raceNum = 1; raceNum <= numRaces; ++raceNum ) {
			data = new StringTokenizer( Main.readln() );

			int max = 0;
			int students = Integer.parseInt( data.nextToken() );
			for ( int s = 0; s < students; ++s ) {
				int speed = Integer.parseInt( data.nextToken() );

				if ( speed > max ) {
					max = speed;
				}
			}

			System.out.println( String.format( "Case %d: %d", raceNum, max ) );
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
