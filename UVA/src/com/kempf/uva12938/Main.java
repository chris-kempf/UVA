package com.kempf.uva12938;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private static Set<String> perfs;

	static {
		perfs = new HashSet<String>();

		for ( int i = 32; i < 100; ++i ) {
			perfs.add( String.valueOf( i * i ) );
		}
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		for ( int t = 1; t <= T; ++t ) {
			char[] n = reader.next().toCharArray();

			int ways = 0;
			for ( int i = 0; i < 4; ++i ) {
				char orig = n[i];

				for ( int d = 0; d < 10; ++d ) {
					n[i] = (char) ( d + '0' );
					if ( n[i] != orig && perfs.contains( new String( n ) ) ) {
						++ways;
					}
				}

				n[i] = orig;
			}

			buffer.append( "Case " ).append( t ).append( ": " ).append( ways ).append( '\n' );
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
