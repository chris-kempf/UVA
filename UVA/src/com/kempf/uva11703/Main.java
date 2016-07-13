package com.kempf.uva11703;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private int[] memo = new int[ 1000001 ];
	private boolean[] calced = new boolean[ 1000001 ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		memo[0] = 1;
		calced[0] = true;
		int term;

		while ( ( term = reader.nextInt() ) != -1 ) {
			buffer.append( eval( term ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int eval( int i ) {
		if ( calced[i] ) {
			return memo[i];
		}

		int rootidx = (int) Math.floor( i - Math.sqrt( i ) );
		int lnidx = (int) Math.floor( Math.log( i ) );
		int sin2 = (int) Math.floor( i * Math.sin( i ) * Math.sin( i ) );

		int r = calced[rootidx] ? memo[rootidx] : eval( rootidx );
		int l = calced[lnidx] ? memo[lnidx] : eval( lnidx );
		int s = calced[sin2] ? memo[sin2] : eval( sin2 );
		calced[i] = true;
		return memo[i] = ( r + l + s ) % 1000000;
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
