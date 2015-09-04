package com.kempf.uva10083;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		StringBuilder buffer = new StringBuilder( 8096 );
		String nums;

		while ( ( nums = reader.readln() ) != null ) {
			StringTokenizer tokes = new StringTokenizer( nums );

			BigInteger t = new BigInteger( tokes.nextToken() );
			int a = Integer.parseInt( tokes.nextToken() );
			int b = Integer.parseInt( tokes.nextToken() );

			buffer.append( '(' ).append( t ).append( '^' ).append( a ).append( "-1)/(" ).append( t ).append( '^' ).append( b ).append( "-1)" );
			BigInteger ta = t.pow( a ).subtract( BigInteger.ONE );
			BigInteger tb = t.pow( b ).subtract( BigInteger.ONE );

			if ( ta.mod( tb ).equals( BigInteger.ZERO ) ) {
				BigInteger div = ta.divide( tb );

				if ( div.toString().length() < 100 ) {
					buffer.append( ' ' ).append( div.toString() ).append( '\n' );
				} else {
					buffer.append( " is not an integer with less than 100 digits.\n" );
				}
			} else {
				buffer.append( " is not an integer with less than 100 digits.\n" );
			}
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
