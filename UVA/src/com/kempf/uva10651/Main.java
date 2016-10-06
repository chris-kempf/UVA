package com.kempf.uva10651;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private Set<String> states = new HashSet<String>();
	private int best;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String p = reader.readln().trim();
			states.clear();
			best = score( p );
			play( p );
			buffer.append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private void play( String s ) {
		int len = s.length();

		for ( int i = 0; i < s.length(); ++i ) {
			if ( s.charAt( i ) == '-' ) {
				//jump right
				if ( i + 2 < len && s.charAt( i + 1 ) == 'o' && s.charAt( i + 2 ) == 'o' ) {
					String next = move( i, i + 2, s );
					if ( !states.contains( next ) ) {
						best = Math.min( best, score( next ) );
						play( next );
					}
				}

				//jump left
				if ( i - 2 >= 0 && s.charAt( i - 2 ) == 'o' && s.charAt( i - 1 ) == 'o' ) {
					String next = move( i, i - 2, s );
					if ( !states.contains( next ) ) {
						best = Math.min( best, score( next ) );
						play( next );
					}
				}
			}
		}
	}

	private String move( int i, int j, String s ) {
		char[] c = s.toCharArray();
		char t = c[i];
		c[i] = c[j];
		c[j] = t;
		c[( i + j ) / 2] = '-';

		return new String( c );
	}

	private int score( String s ) {
		int ps = 0;

		for ( char c : s.toCharArray() ) {
			if ( c == 'o' ) {
				++ps;
			}
		}

		return ps;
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
