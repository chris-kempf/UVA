package com.kempf.uva11498;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		StringTokenizer data;

		while ( true ) {
			int K = Integer.parseInt( readNextNonEmptyLine().trim() );

			if ( K == 0 ) {
				break;
			}

			data = new StringTokenizer( readNextNonEmptyLine() );
			int x = Integer.parseInt( data.nextToken() );
			int y = Integer.parseInt( data.nextToken() );

			for ( int i = 0; i < K; ++i ) {
				data = new StringTokenizer( readNextNonEmptyLine() );
				int x1 = Integer.parseInt( data.nextToken() );
				int y1 = Integer.parseInt( data.nextToken() );

				if ( x1 == x || y1 == y ) {
					System.out.println( "divisa" );
				} else if ( x1 < x ) {
					if ( y1 < y ) {
						System.out.println( "SO" );
					} else {
						System.out.println( "NO" );
					}
				} else {
					if ( y1 < y ) {
						System.out.println( "SE" );
					} else {
						System.out.println( "NE" );
					}
				}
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
