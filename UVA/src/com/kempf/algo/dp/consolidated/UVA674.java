package com.kempf.algo.dp.consolidated;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class UVA674 {
	private static int[][] ways;
	private static int[] denoms = new int[] { 1, 5, 10, 25, 50 };
	
	static {
		int i, j, x, y;

		// We need n+1 rows as the table is constructed in bottom up manner using 
		// the base case 0 value case (n = 0)
		ways = new int[ 7500 ][ 5 ];
		int m = denoms.length;

		// Fill the entries for 0 value case (n = 0)
		for ( i = 0; i < m; i++ ) {
			ways[0][i] = 1;
		}

		// Fill rest of the table entries in bottom up manner  
		for ( i = 1; i < 7500; i++ ) {
			for ( j = 0; j < m; j++ ) {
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

		while ( ( input = UVA674.readln() ) != null ) {
			int idx = Integer.parseInt( input.trim() );
			System.out.println( ways[idx][4] );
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
		UVA674 solver = new UVA674();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
