package com.kempf.uva568;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class CopyOfMain {

	private static int[] lasts;

	static {
		lasts = new int[ 10001 ];
		lasts[1] = 1;
	}

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;
		StringBuilder buffer = new StringBuilder( 10000 );

		while ( ( n = reader.nextInt() ) != -1 ) {
			buffer.append( last( n ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private static int last( int f ) {
		BigInteger fact = BigInteger.ONE;

		for ( int i = 2; i <= f; ++i ) {
			fact = fact.multiply( BigInteger.valueOf( i ) );
		}

		return lastDigit( fact );
	}

	private static void init() {
		BigInteger fact = BigInteger.ONE;

		for ( int i = 2; i < lasts.length; ++i ) {
			fact = fact.multiply( BigInteger.valueOf( i ) );
			lasts[i] = lastDigit( fact );
			if ( i % 1000 == 0 ) {
				System.out.println( i );
			}
		}

		System.out.println( "done" );
	}

	private static int lastDigit( BigInteger fact ) {
		String num = fact.toString();
		int idx = num.length() - 1;

		while ( num.charAt( idx ) == '0' ) {
			--idx;
		}

		return num.charAt( idx ) - '0';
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

	public static void main( String args[] ) {
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
