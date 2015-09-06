package com.kempf.uva10339;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private static final BigInteger SECS_HALF_DAY = BigInteger.valueOf( 43200 );
	private static final BigInteger SECS_DAY = BigInteger.valueOf( 86400 );
	private static final BigInteger SECS_HOUR = BigInteger.valueOf( 3600 );
	private static final BigInteger HOURS = BigInteger.valueOf( 12 );
	private static final BigInteger MINS = BigInteger.valueOf( 60 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 16384 );

		while ( true ) {
			int alag = reader.nextInt();

			if ( alag == -1 ) {
				break;
			}

			int blag = reader.nextInt();

			BigInteger dif = BigInteger.valueOf( Math.abs( alag - blag ) );
			BigInteger result = SECS_HALF_DAY.multiply( SECS_DAY.subtract( BigInteger.valueOf( alag ) ).divide( dif ) ).mod( SECS_HALF_DAY )
					.add( BigInteger.valueOf( 30 ) );

			buffer.append( String.format( "%d %d %02d:%02d\n", alag, blag, result.divide( SECS_HOUR ).mod( HOURS ).equals( BigInteger.ZERO ) ? 12
					: result.divide( SECS_HOUR ).mod( HOURS ).intValue(), result.divide( MINS ).mod( MINS ).intValue() ) );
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
