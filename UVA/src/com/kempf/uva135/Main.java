package com.kempf.uva135;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {

	void solve() throws IOException {
		String input;

		while ( ( input = readNextNonEmptyLine() ) != null ) {
			processRect( Integer.parseInt( input.trim() ) );
		}
	}

	private void processRect( int k ) {
		int n = k * k - k + 1;
		int[][] grid = new int[ n ][ n ];

		for ( int r = 0; r < n; ++r ) {
			placeForRow( r, grid );
		}
	}

	private void placeForRow( int row, int[][] grid ) {

	}

	private boolean canPlaceAtRowAndCol( int row, int col, int[][] grid ) {
		
		return false;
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
