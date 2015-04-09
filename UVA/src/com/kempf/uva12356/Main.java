package com.kempf.uva12356;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] rights;
	private static int[] lefts;

	static {
		rights = new int[ 100002 ];
		lefts = new int[ 100002 ];

		for ( int i = 1; i < 100001; ++i ) {
			lefts[i] = i - 1;
			rights[i] = i + 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] right = new int[ 100002 ];
		int[] left = new int[ 100002 ];
		StringBuilder buffer = new StringBuilder( 8096 );

		while ( true ) {
			buffer.setLength( 0 );
			int S = reader.nextInt();
			int lossReports = reader.nextInt();

			if ( S == 0 && lossReports == 0 ) {
				break;
			}

			System.arraycopy( lefts, 0, left, 0, S + 1 );
			System.arraycopy( rights, 0, right, 0, S + 1 );

			for ( int i = 0; i < lossReports; ++i ) {
				int leftSoldier = reader.nextInt();
				int rightSoldier = reader.nextInt();

				if ( rightSoldier < leftSoldier ) {
					int temp = leftSoldier;
					leftSoldier = rightSoldier;
					rightSoldier = temp;
				}

				String lefty = null;
				String righty = null;

				int aliveLeft = left[leftSoldier];
				if ( aliveLeft == 0 ) {
					lefty = "*";
				} else {
					lefty = String.valueOf( aliveLeft );
				}

				int aliveRight = right[rightSoldier];
				if ( aliveRight > S ) {
					righty = "*";
				} else {
					righty = String.valueOf( aliveRight );
				}

				buffer.append( lefty ).append( ' ' ).append( righty ).append( '\n' );
				left[right[rightSoldier]] = left[leftSoldier];
				right[left[leftSoldier]] = right[rightSoldier];
			}

			buffer.append( '-' ).append( '\n' );
			System.out.print( buffer.toString() );
		}

	}

	private static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String next() {
			while ( tokenizer == null || !tokenizer.hasMoreTokens() ) {
				try {
					String line = reader.readLine();

					if ( line != null ) {
						tokenizer = new StringTokenizer( line );
					} else {
						return null;
					}
				} catch ( IOException e ) {
					throw new RuntimeException( e );
				}
			}

			return tokenizer.nextToken();
		}

		public int nextInt() {
			return Integer.parseInt( next() );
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
