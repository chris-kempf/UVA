package com.kempf.uva12718;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			String p = reader.readln().trim();
			int ps = p.length();
			int length = p.length();
			Set<Character> pally = new HashSet<Character>();

			//odds
			for ( int j = 1; j < length - 1; ++j ) {
				pally.clear();

				pally.add( p.charAt( j ) );
				int left = j - 1;
				int right = j + +1;
				int len = 1;

				while ( left >= 0 && right < length ) {
					++ps;
					pally.add( p.charAt( left ) );
					pally.add( p.charAt( right ) );

					int legit = len + 1;
					if ( pally.size() <= legit ) {
						++ps;
					}
					--left;
					++right;
					++len;
				}
			}

			//evens
			for ( int j = 1; j < length; ++j ) {
				int left = j - 1;
				int right = j;

				while ( left >= 0 && right < length && p.charAt( left ) == p.charAt( right ) ) {
					++ps;
					--left;
					++right;
				}
			}

			buffer.append( "Case " ).append( i ).append( ": " ).append( ps ).append( '\n' );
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
