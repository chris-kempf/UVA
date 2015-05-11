package com.kempf.uva264;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static int[] triags;

	static {
		triags = new int[ 5000 ];
		triags[1] = 1;

		for ( int i = 2; i < triags.length; ++i ) {
			triags[i] = triags[i - 1] + i;
		}
	}

	void solve() throws IOException {
		String input;

		while ( ( input = Main.readln() ) != null ) {
			int num = Integer.parseInt( input.trim() );
			if ( num == 1 ) {
				print( 1, 1, 1 );
				continue;
			}

			int idx = Arrays.binarySearch( triags, num );

			int row = idx;
			if ( idx < 0 ) {
				row = -( idx + 1 );
			}

			int headTriag = triags[row];

			if ( row % 2 == 0 ) {
				int r = num - triags[row - 1];
				int c = headTriag - num + 1;
				print( num, r, c );
			} else {
				int r = headTriag - num + 1;
				int c = num - triags[row - 1];
				print( num, r, c );
			}
		}
	}

	private void print( int term, int num, int denom ) {
		System.out.println( String.format( "TERM %d IS %d/%d", term, num, denom ) );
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
