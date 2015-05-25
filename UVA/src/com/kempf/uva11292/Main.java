package com.kempf.uva11292;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int heads;
		int numKnights;
		ArrayList<Integer> knightQ = new ArrayList<Integer>();
		LinkedList<Integer> dragonQ = new LinkedList<Integer>();
		StringBuilder buffer = new StringBuilder( 16000 );

		while ( true ) {
			knightQ.clear();
			dragonQ.clear();
			heads = reader.nextInt();
			numKnights = reader.nextInt();

			if ( heads == 0 && numKnights == 0 ) {
				break;
			}

			for ( int i = 0; i < heads; ++i ) {
				dragonQ.add( reader.nextInt() );
			}

			for ( int i = 0; i < numKnights; ++i ) {
				knightQ.add( reader.nextInt() );
			}

			long cost = 0;
			boolean dragonLives = false;
			Collections.sort( knightQ );
			Collections.sort( dragonQ );

			while ( !dragonQ.isEmpty() ) {
				int nextHead = dragonQ.remove();
				int idx = Collections.binarySearch( knightQ, nextHead );

				if ( idx < 0 ) {
					int adjIdx = -( idx + 1 );

					if ( adjIdx < knightQ.size() ) {
						cost += knightQ.get( adjIdx );
						knightQ.remove( adjIdx );
					} else {
						dragonLives = true;
						break;
					}
				} else {
					cost += knightQ.get( idx );
					knightQ.remove( idx );
				}
			}

			if ( dragonLives ) {
				buffer.append( "Loowater is doomed!" ).append( '\n' );
			} else {
				buffer.append( cost ).append( '\n' );
			}
		}

		System.out.print( buffer );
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
