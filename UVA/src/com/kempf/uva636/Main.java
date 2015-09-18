package com.kempf.uva636;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int MAX = 1000000000;
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;

		while ( ( n = reader.nextInt() ) != 0 ) {
			String nstr = String.valueOf( n );

			for ( int b = 1; b < 100; ++b ) {
				int sq = inBase( nstr, b );

				if ( sq != -1 ) {
					int root = (int) Math.round( Math.sqrt( sq ) );

					if ( root * root == sq ) {
						buffer.append( b ).append( '\n' );
						break;
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private int inBase( String num, int base ) {
		if ( isValidBaseForNum( num, base ) ) {
			long pow = 1;
			long res = 0;

			for ( int i = num.length() - 1; i >= 0; --i ) {
				long next = num.charAt( i ) - '0';
				res += next * pow;
				pow *= base;

				if ( res >= MAX ) {
					return -1;
				}
			}

			return (int) res;
		}

		return -1;
	}

	private boolean isValidBaseForNum( String num, int base ) {
		char basec = (char) ( base + '0' );
		if ( base >= 10 ) {
			basec = (char) ( base - 10 + 'A' );
		}

		for ( char ch : num.toCharArray() ) {
			if ( ch >= basec ) {
				return false;
			}
		}

		return true;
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
