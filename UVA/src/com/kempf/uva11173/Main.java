package com.kempf.uva11173;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static int[] mask;

	static {
		mask = new int[ 31 ];

		mask[0] = 1;
		for ( int i = 1; i < mask.length; ++i ) {
			mask[i] = mask[i - 1] << 1;
		}
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		StringBuilder buffer = new StringBuilder( 500000 );

		for ( int i = 0; i < cases; ++i ) {
			int n = reader.nextInt();
			int k = reader.nextInt();

			buffer.append( binaryToGray( k ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int binaryToGray( int num ) {
		return ( num >> 1 ) ^ num;
	}

	protected int grayToBinary( int n, int k ) {
		for ( int mask = k >> 1; mask != 0; mask = mask >> 1 ) {
			k = k ^ mask;
		}

		return k;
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
