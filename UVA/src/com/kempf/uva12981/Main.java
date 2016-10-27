package com.kempf.uva12981;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int[] idx = new int[] { 0, 1, 3, 2 };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		int[] a = new int[ 4 ];
		int[] b = new int[ 4 ];

		for ( int t = 0; t < T; ++t ) {
			for ( int i = 0; i < 4; ++i ) {
				a[idx[i]] = reader.nextInt();
			}
			for ( int i = 0; i < 4; ++i ) {
				b[idx[i]] = reader.nextInt();
			}

			boolean pos = false;

			for ( int s = 0; s < 4; ++s ) {
				int i = 0;
				boolean good = true;

				for ( int j = s; j < s + 4; ++j ) {
					if ( a[i++] != b[j % 4] ) {
						good = false;
						break;
					}
				}

				if ( good ) {
					pos = true;
					break;
				}
			}

			buffer.append( "Case #" ).append( t + 1 ).append( ": " ).append( pos ? "POSSIBLE" : "IMPOSSIBLE" ).append( '\n' );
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
