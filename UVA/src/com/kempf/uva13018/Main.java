package com.kempf.uva13018;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		boolean first = true;

		while ( true ) {
			int a = reader.nextInt();

			if ( a == -1 ) {
				break;
			}

			if ( !first ) {
				buffer.append( '\n' );
			}

			int b = reader.nextInt();
			int[] cts = new int[ a + b + 1 ];

			int max = 0;
			for ( int ai = 1; ai <= a; ++ai ) {
				for ( int bi = 1; bi <= b; ++bi ) {
					int curCt = ++cts[ai + bi];

					if ( curCt > max ) {
						max = curCt;
					}
				}
			}

			for ( int i = 1, lim = a + b; i < lim; ++i ) {
				if ( cts[i] == max ) {
					buffer.append( i ).append( '\n' );
				}
			}

			first = false;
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
