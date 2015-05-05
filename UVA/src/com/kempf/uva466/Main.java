package com.kempf.uva466;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int dims;
		int patternNum = 1;

		while ( ( dims = reader.nextInt() ) != -1 ) {
			char[][] orig = new char[ dims ][];
			char[][] trans = new char[ dims ][];

			for ( int i = 0; i < dims; ++i ) {
				orig[i] = reader.next().toCharArray();
				trans[i] = reader.next().toCharArray();
			}

			rotate( orig, trans, patternNum );
			++patternNum;
		}
	}

	private void rotate( char[][] orig, char[][] trans, int patternNum ) {
		if ( matches( orig, trans ) ) {
			System.out.println( String.format( "Pattern %d was preserved.", patternNum ) );
			return;
		}

		for ( int i = 1; i < 4; ++i ) {
			orig = rotate( orig );

			if ( matches( orig, trans ) ) {
				System.out.println( String.format( "Pattern %d was rotated %d degrees.", patternNum, i * 90 ) );
				return;
			}
		}

		orig = rotate( orig );
		char[][] mirrored = mirror( orig );

		if ( matches( mirrored, trans ) ) {
			System.out.println( String.format( "Pattern %d was reflected vertically.", patternNum ) );
			return;
		}

		for ( int i = 1; i < 4; ++i ) {
			mirrored = rotate( mirrored );

			if ( matches( mirrored, trans ) ) {
				System.out.println( String.format( "Pattern %d was reflected vertically and rotated %d degrees.", patternNum, i * 90 ) );
				return;
			}
		}

		System.out.println( String.format( "Pattern %d was improperly transformed.", patternNum ) );
	}

	private char[][] mirror( char[][] grid ) {
		int size = grid.length;
		char[][] mirror = new char[ size ][ size ];

		for ( int i = 0; i < grid.length; ++i ) {
			mirror[size - 1 - i] = grid[i];
		}

		return mirror;
	}

	private boolean matches( char[][] orig, char[][] trans ) {
		for ( int i = 0; i < orig.length; ++i ) {
			for ( int j = 0; j < orig[i].length; ++j ) {
				if ( orig[i][j] != trans[i][j] ) {
					return false;
				}
			}
		}

		return true;
	}

	private char[][] rotate( char[][] grid ) {
		int size = grid.length;
		char[][] rot = new char[ size ][ size ];
		int curCol = size - 1;

		for ( int r = 0; r < size; ++r ) {
			for ( int c = 0; c < size; ++c ) {
				rot[c][curCol] = grid[r][c];
			}

			--curCol;
		}

		return rot;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					tokenizer = new StringTokenizer( reader.readLine() );
				} catch ( Throwable e ) {
					return null;
				}

			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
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
