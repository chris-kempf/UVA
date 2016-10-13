package com.kempf.uva485;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		buffer.append( "1\n" );
		buffer.append( "1 1\n" );
		buffer.append( "1 2 1\n" );

		BigInteger cutoff = BigInteger.TEN.pow( 60 );
		BigInteger[] row = new BigInteger[] { BigInteger.ONE, BigInteger.valueOf( 2 ), BigInteger.ONE };

		boolean done = false;
		while ( !done ) {
			BigInteger[] nr = new BigInteger[ row.length + 1 ];
			nr[0] = BigInteger.ONE;
			nr[nr.length - 1] = BigInteger.ONE;

			for ( int i = 0; i < row.length - 1; ++i ) {
				BigInteger next = row[i].add( row[i + 1] );
				nr[i + 1] = next;

				if ( cutoff.compareTo( next ) <= 0 ) {
					done = true;
				}
			}

			for ( int k = 0; k < nr.length; ++k ) {
				if ( k > 0 ) {
					buffer.append( ' ' );
				}

				buffer.append( nr[k] );
			}

			buffer.append( '\n' );
			row = nr;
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
