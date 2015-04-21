package com.kempf.uva10340;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			if ( !data.hasMoreTokens() ) {
				System.out.println( "Yes" );
				continue;
			}

			String one = data.nextToken();

			if ( !data.hasMoreTokens() ) {
				System.out.println( "No" );
				continue;
			}

			String two = data.nextToken();
			processLCS( one, two );
		}
	}

	private void processLCS( String one, String two ) {
		int[][] count = new int[ one.length() + 1 ][ two.length() + 1 ];
		int lenOne = one.length();
		int lenTwo = two.length();

		for ( int i = 1; i <= lenOne; ++i ) {
			for ( int j = 1; j <= lenTwo; ++j ) {
				if ( one.charAt( i - 1 ) == two.charAt( j - 1 ) ) {
					count[i][j] = count[i - 1][j - 1] + 1;
				} else {
					count[i][j] = Math.max( count[i][j - 1], count[i - 1][j] );
				}
			}
		}

		if ( count[lenOne][lenTwo] == lenOne ) {
			System.out.println( "Yes" );
		} else {
			System.out.println( "No" );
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
