package com.kempf.uva125;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int UNSET = -1;

	void solve() throws IOException {
		String input;
		StringTokenizer data;
		int streetsProcessed = 0;
		int numStreets = UNSET;
		int i = UNSET;
		int j = UNSET;
		int cityIdx = 0;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			data = new StringTokenizer( input );

			while ( data.hasMoreTokens() ) {
				if ( numStreets == UNSET ) {
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
				} else if ( numStreets == streetsProcessed ) {
					process( cityIdx++ );
					numStreets = Integer.parseInt( data.nextToken() );
					streetsProcessed = 0;
				} else if ( i == UNSET ) {
					i = Integer.parseInt( data.nextToken() );
				} else if ( j == UNSET ) {
					j = Integer.parseInt( data.nextToken() );

					//add i, j edge
					i = UNSET;
					j = UNSET;
					++streetsProcessed;
				}

				if ( numStreets == streetsProcessed ) {
					process( cityIdx++ );
					i = UNSET;
					j = UNSET;
					streetsProcessed = 0;
					numStreets = UNSET;
				}
			}
		}
	}

	private void process( int cityIdx ) {
		System.out.println( "matrix for city " + cityIdx );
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
