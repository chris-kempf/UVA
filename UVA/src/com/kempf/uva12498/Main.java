package com.kempf.uva12498;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	private static final int NO_MOVE = -1;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int r = reader.nextInt();
			int c = reader.nextInt();

			char[][] mall = new char[ r ][];
			for ( int j = 0; j < r; ++j ) {
				mall[j] = reader.next().toCharArray();
			}

			minMoves( mall, c, i );
		}
	}

	private void minMoves( char[][] mall, int cols, int caseid ) {
		int min = Integer.MAX_VALUE;

		for ( int c = 0; c < cols; ++c ) {
			int curMoves = 0;

			for ( int r = 0; r < mall.length; ++r ) {
				if ( mall[r][c] == '1' ) {
					int nextLeft = nextGap( r, c, mall, -1, cols );
					int nextRight = nextGap( r, c, mall, 1, cols );

					if ( nextLeft == NO_MOVE && nextRight == NO_MOVE ) {
						curMoves = -1;
						break;
					} else if ( nextLeft == NO_MOVE ) {
						curMoves += nextRight - c;
					} else if ( nextRight == NO_MOVE ) {
						curMoves += c - nextLeft;
					} else {
						curMoves += Math.min( c - nextLeft, nextRight - c );
					}
				}
			}

			if ( curMoves != NO_MOVE && curMoves < min ) {
				min = curMoves;
			}
		}

		if ( min == Integer.MAX_VALUE ) {
			min = -1;
		}

		System.out.println( String.format( "Case %d: %d", caseid, min ) );
	}

	private int nextGap( int r, int c, char[][] mall, int delta, int cols ) {
		while ( c >= 0 && c < cols ) {
			if ( mall[r][c] == '0' ) {
				break;
			} else {
				c += delta;
			}
		}

		if ( c < 0 || c >= cols ) {
			return NO_MOVE;
		}

		return c;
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
