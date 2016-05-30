package com.kempf.uva12700;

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

		for ( int i = 1; i <= cases; ++i ) {
			int matches = reader.nextInt();
			int[] counts = new int[ 4 ];
			char[] outcomes = reader.next().toCharArray();

			for ( int m = 0; m < matches; ++m ) {
				++counts[Outcome.valueOf( String.valueOf( outcomes[m] ) ).ordinal()];
			}

			buffer.append( "Case " ).append( i ).append( ": " );
			classify( i, counts, matches );
		}

		System.out.print( buffer );
	}

	private void classify( int serial, int[] counts, int matches ) {
		if ( counts[Outcome.A.ordinal()] == matches ) {
			buffer.append( "ABANDONED" ).append( '\n' );
		} else if ( counts[Outcome.B.ordinal()] == counts[Outcome.W.ordinal()] ) {
			buffer.append( "DRAW " ).append( counts[Outcome.B.ordinal()] ).append( ' ' ).append( counts[Outcome.T.ordinal()] ).append( '\n' );
		} else if ( counts[Outcome.W.ordinal()] == 0 && counts[Outcome.T.ordinal()] == 0 ) {
			buffer.append( "BANGLAWASH" ).append( '\n' );
		} else if ( counts[Outcome.B.ordinal()] == 0 && counts[Outcome.T.ordinal()] == 0 ) {
			buffer.append( "WHITEWASH" ).append( '\n' );
		} else if ( counts[Outcome.B.ordinal()] > counts[Outcome.W.ordinal()] ) {
			buffer.append( "BANGLADESH " ).append( counts[Outcome.B.ordinal()] ).append( " - " ).append( counts[Outcome.W.ordinal()] ).append( '\n' );
		} else {
			buffer.append( "WWW " ).append( counts[Outcome.W.ordinal()] ).append( " - " ).append( counts[Outcome.B.ordinal()] ).append( '\n' );
		}
	}

	private static enum Outcome {
		B, W, T, A;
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
