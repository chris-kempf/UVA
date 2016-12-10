package com.kempf.uva12506;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			String[] ns = new String[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.readln().trim();
			}

			Arrays.sort( ns );
			buffer.append( count( ns ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int count( String[] ns ) {
		int len = 0;

		String prev = "";
		int N = ns.length;
		for ( int n = 0; n < N; ++n ) {
			String cur = ns[n];
			String next = n != N - 1 ? ns[n + 1] : "";

			boolean unTop = prev.length() == 0;
			boolean unBottom = next.length() == 0;

			int i = 0;
			while ( !unTop || !unBottom ) {
				if ( !unTop ) {
					if ( cur.charAt( i ) != prev.charAt( i ) ) {
						unTop = true;
					}
				}

				if ( !unBottom ) {
					if ( cur.charAt( i ) != next.charAt( i ) ) {
						unBottom = true;
					}
				}

				++i;
			}
			
			prev = cur;
			len += i;
		}

		return len;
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
