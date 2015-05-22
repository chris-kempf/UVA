package com.kempf.uva357;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int MAX = 30001;

	private static long[][] ways;
	private static int[] denoms = new int[] { 1, 5, 10, 25, 50 };
	static {
		 long x, y;

		// We need n+1 rows as the table is constructed in bottom up manner using 
		// the base case 0 value case (n = 0)
		ways = new long[ MAX ][ 5 ];
		int m = denoms.length;

		// Fill the entries for 0 value case (n = 0)
		for ( int i = 0; i < m; i++ ) {
			ways[0][i] = 1;
		}

		// Fill rest of the table entries in bottom up manner  
		for ( int i = 1; i < MAX; i++ ) {
			for ( int j = 0; j < m; j++ ) {
				// Count of solutions including S[j]
				x = ( i - denoms[j] >= 0 ) ? ways[i - denoms[j]][j] : 0;

				// Count of solutions excluding S[j]
				y = ( j >= 1 ) ? ways[i][j - 1] : 0;

				// total count
				ways[i][j] = x + y;
			}
		}
	}

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int idx = Integer.parseInt( input.trim() );

			if ( ways[idx][4] == 1 ) {
				System.out.println( String.format( "There is only 1 way to produce %d cents change.", idx ) );
			} else {
				System.out.println( String.format( "There are %d ways to produce %d cents change.", ways[idx][4], idx ) );
			}
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
