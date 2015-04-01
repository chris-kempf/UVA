package com.kempf.uva11221;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Main {
	private static final int NO_MAG = -1;
	private static final String NO_MAG_RES = "No magic :(";

	void solve() throws IOException {
		int T = Integer.parseInt( Main.readln().trim() );

		for ( int i = 0; i < T; ++i ) {
			System.out.println( String.format( "Case #%d:", i + 1 ) );
			String magic = Main.readln().trim();
			int magicValue = checkForMagic( magic );

			if ( magicValue == NO_MAG ) {
				System.out.println( NO_MAG_RES );
			} else {
				System.out.println( magicValue );
			}
		}
	}

	private int checkForMagic( String mPal ) {
		String clean = strip( mPal );
		int dims = (int) Math.sqrt( clean.length() );

		if ( dims * dims == clean.length() ) {
			return getGridMagic( clean, dims );
		}

		return NO_MAG;
	}

	private int getGridMagic( String clean, int dims ) {
		char[][] grid = toGrid( clean, dims );

		StringBuilder rowMajor = new StringBuilder( dims * dims );
		StringBuilder colMajor = new StringBuilder( dims * dims );

		for ( int i = 0; i < dims; ++i ) {
			for ( int j = 0; j < dims; ++j ) {
				rowMajor.append( grid[i][j] );
				colMajor.append( grid[j][i] );
			}
		}

		String rowMajorStr = rowMajor.toString();

		if ( isPal( rowMajorStr ) ) {
			if ( rowMajorStr.equals( colMajor.toString() ) ) {
				return dims;
			}
		}

		return NO_MAG;
	}

	private boolean isPal( String pos ) {
		int len = pos.length();

		for ( int i = 0; i < len; ++i ) {
			if ( pos.charAt( i ) != pos.charAt( len - i - 1 ) ) {
				return false;
			}
		}

		return true;
	}

	private char[][] toGrid( String clean, int dims ) {
		char[][] grid = new char[ dims ][ dims ];

		int idx = 0;
		for ( char c : clean.toCharArray() ) {
			grid[idx / dims][idx % dims] = c;
			++idx;
		}

		return grid;
	}

	private String strip( String pos ) {
		pos = pos.toLowerCase();
		StringBuilder buffer = new StringBuilder( pos.length() );

		for ( char c : pos.toCharArray() ) {
			if ( Character.isAlphabetic( c ) ) {
				buffer.append( c );
			}
		}

		return buffer.toString();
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
