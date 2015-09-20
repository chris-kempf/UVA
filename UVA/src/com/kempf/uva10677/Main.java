package com.kempf.uva10677;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int b1 = reader.nextInt();
			int b2 = reader.nextInt();
			int r1 = reader.nextInt();
			int r2 = reader.nextInt();
			boolean foundIt = false;

			for ( int j = r2 - 1; !foundIt && j > r1; --j ) {
				if ( numInBasesAreMultiples( j, b1, b2 ) ) {
					foundIt = true;
					buffer.append( j ).append( '\n' );
				}
			}

			if ( !foundIt ) {
				buffer.append( "Non-existent.\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean numInBasesAreMultiples( int num, int b1, int b2 ) {
		byte[] b1Numerals = numeralsInBase( num, b1 );
		int valB2 = valOfNumeralsInBase( b1Numerals, b2 );
		return num % valB2 == 0 || valB2 % num == 0;
	}

	private int valOfNumeralsInBase( byte[] numerals, int base ) {
		int pow = 1;
		int num = 0;

		for ( int i = numerals.length - 1; i >= 0; --i ) {
			num += numerals[i] * pow;
			pow *= base;
		}

		return num;
	}

	private byte[] numeralsInBase( int num, int base ) {
		byte[] numerals = new byte[ 4 ];

		int numIdx = 3;
		while ( num > 0 ) {
			numerals[numIdx--] = (byte) ( num % base );
			num /= base;
		}

		return numerals;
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
