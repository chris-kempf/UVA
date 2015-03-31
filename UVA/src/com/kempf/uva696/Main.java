package com.kempf.uva696;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[][] knights = new int[ 2 ][ 600 ];
	private static int[] count = new int[ 501 ];

	static {
		for ( int i = 1; i < 501; i += 4 ) {
			for ( int j = 0; j < 4; ++j ) {
				if ( j == 0 || j == 1 ) {
					knights[0][j + i] = 1;
				}
			}
		}

		for ( int i = 1; i < count.length; ++i ) {
			if ( knights[0][i] == 1 ) {
				count[i] = count[i - 1] + 2;
			} else {
				count[i] = count[i - 1];
			}
		}
	}

	void solve() throws IOException {
		String input;
		StringTokenizer data;

		while ( ( input = Main.readln() ) != null ) {
			data = new StringTokenizer( input );

			int rows = Integer.parseInt( data.nextToken() );
			int cols = Integer.parseInt( data.nextToken() );

			if ( rows == 0 && cols == 0 ) {
				break;
			}

			int knights = ( rows * cols + 1 ) / 2;
			if ( rows == 2 && cols >= 2 || cols == 2 && rows >= 2 ) {
				knights = count[Math.max( rows, cols )];
			}

			if ( cols == 1 ) {
				knights = rows;
			}

			if ( rows == 1 ) {
				knights = cols;
			}

			System.out.println( String.format( "%d knights may be placed on a %d row %d column board.", knights, rows, cols ) );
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
