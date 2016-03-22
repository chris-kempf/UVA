package com.kempf.uva10446;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private BigInteger[][] memo;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		init();
		int N;
		int serial = 1;

		while ( ( N = reader.nextInt() ) <= 60 ) {
			buffer.append( "Case " ).append( serial++ ).append( ": " );
			int back = reader.nextInt();

			if ( N < 0 ) {
				buffer.append( "1\n" );
			} else {
				buffer.append( memo[N][back] ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private void init() {
		memo = new BigInteger[ 62 ][ 61 ];
		Arrays.fill( memo[1], BigInteger.ONE );
		for ( int n = 2; n <= 61; ++n ) {
			for ( int b = 1; b <= 60; ++b ) {
				memo[n][b] = trib( n, b ).add( BigInteger.ONE );
			}
		}

		Arrays.fill( memo[0], BigInteger.ONE );
		for ( int n = 1; n < memo.length; ++n ) {
			memo[n][0] = BigInteger.ONE;
		}
	}

	private BigInteger trib( int n, int back ) {
		if ( n <= 1 ) {
			return BigInteger.ONE;
		}

		if ( memo[n][back] != null ) {
			return memo[n][back];
		}

		BigInteger sum = BigInteger.ZERO;
		for ( int i = 1; i <= back; ++i ) {
			sum = sum.add( trib( n - i, back ) );
		}

		return sum;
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

	static class FastIntInputReader {
		private BufferedReader reader;
		private int idx;
		private String next;
		private int len;

		public FastIntInputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
		}

		public void next() throws IOException {
			next = reader.readLine().trim();
			idx = 0;
			len = next.length();
		}

		public int nextInt() throws IOException {
			if ( next == null || idx >= len ) {
				next();
			}

			while ( idx < len && next.charAt( idx ) == ' ' ) {
				++idx;
			}

			int num = 0;
			char ch;
			boolean neg = false;
			while ( idx < len && ( ch = next.charAt( idx ) ) != ' ' ) {
				if ( ch == '-' ) {
					neg = true;
				} else {
					num *= 10;
					num += ch - 48;
				}

				++idx;
			}

			return neg ? -num : num;
		}
	}

	public static void main( String args[] ) throws IOException {
		new Main().solve();
	}

}
