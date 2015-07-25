package com.kempf.uva568;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private static final int MAX = 10000;
	private static int[] lastDigs = new int[ MAX + 1 ];

	static {
		lastDigs[1] = 1;
		BigInteger fact = BigInteger.ONE;

		for ( int i = 2; i <= MAX; ++i ) {
			fact = fact.multiply( BigInteger.valueOf( stripZeros( i ) ) );

			String f = fact.toString().replaceAll( "[0]*$", "" );
			lastDigs[i] = f.charAt( f.length() - 1 ) - '0';
			int lastTenIdx = f.length() < 10 ? 0 : f.length() - 10;
			fact = new BigInteger( f.substring( lastTenIdx ) );
		}
	}

	private static int stripZeros( int N ) {
		while ( N % 10 == 0 ) {
			N /= 10;
		}

		return N;
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			System.out.println( String.format( "%5d -> %d", N,  lastDigs[N] ) );
		}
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

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
