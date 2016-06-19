package com.kempf.uva10570;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int A;

		while ( ( A = reader.nextInt() ) != 0 ) {
			int[] table = new int[ A ];
			int oneidx = 0;

			for ( int i = 0; i < A; ++i ) {
				table[i] = reader.nextInt();

				if ( table[i] == 1 ) {
					oneidx = i;
				}
			}

			int copied = 0;
			int[] clock = new int[ A ];
			for ( int i = oneidx; copied < A; ++i ) {
				clock[copied++] = table[i % A];
			}

			copied = 0;
			int[] counter = new int[ A ];
			for ( int i = oneidx + A; copied < A; --i ) {
				counter[copied++] = table[i % A];
			}

			buffer.append( Math.min( invs( counter ), invs( clock ) ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int invs( int[] a ) {
		int inv = 0;

		for ( int i = 0; i < a.length; ++i ) {
			for ( int j = i + 1; j < a.length; ++j ) {
				if ( a[i] > a[j] ) {
					++inv;
				}
			}
		}

		return inv;
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
		}

		public String readln() throws IOException {
			return reader.readLine();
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
