package com.kempf.uva10812;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;

		int cases = Integer.parseInt( Main.readln() );
		for ( int i = 0; i < cases; ++i ) {
			data = new StringTokenizer( Main.readln() );
			processScores( Integer.parseInt( data.nextToken() ), Integer.parseInt( data.nextToken() ) );
		}
	}

	private void processScores( int a, int b ) {
		int one = ( a + b ) / 2;
		int two = one - b;

		if ( one >= two && two >= 0 && one + two == a ) {
			System.out.println( one + " " + two );
		} else {
			System.out.println( "impossible" );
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
