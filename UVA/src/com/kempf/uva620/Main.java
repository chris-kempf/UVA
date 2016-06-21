package com.kempf.uva620;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			String O = reader.next();

			if ( "A".equals( O ) ) {
				buffer.append( "SIMPLE\n" );
			} else if ( fullyGrown( O ) ) {
				buffer.append( "FULLY-GROWN\n" );
			} else if ( O.startsWith( "B" ) && O.endsWith( "A" ) && fullyGrown( O.substring( 1, O.length() - 1 ) ) ) {
				buffer.append( "MUTAGENIC\n" );
			} else {
				buffer.append( "MUTANT\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean fullyGrown( String O ) {
		return O.matches( "^A[AB]+$" );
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
