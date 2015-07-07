package com.kempf.uva795;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String sandy;

		while ( ( sandy = reader.readln() ) != null ) {
			if ( sandy.isEmpty() ) {
				System.out.println();
			} else {
				System.out.println( decrypt( sandy.toCharArray() ) );
			}
		}
	}

	private String decrypt( char[] cipher ) {
		char[] revedPlain = new char[ cipher.length ];
		int rounds = cipher.length / 36;
		int idx = 0;

		for ( int i = 0; i < rounds; ++i ) {
			int offSet = 36 * i;

			for ( Sandorf sands : Sandorf.values() ) {
				for ( int j = 0; j < sands.idxs.length; ++j ) {
					revedPlain[idx++] = cipher[offSet + sands.idxs[j]];
				}
			}
		}

		char[] plain = new char[ cipher.length ];
		idx = plain.length - 1;
		for ( int i = 0; i < plain.length; ++i ) {
			plain[i] = revedPlain[idx--];
		}

		return new String( plain ).replaceAll( "[#]+$", "" );
	}

	private static enum Sandorf {
		One(
				new int[] { 1, 3, 5, 10, 14, 19, 22, 29, 33 } ),
		Two(
				new int[] { 8, 11, 15, 18, 23, 26, 28, 31, 35 } ),
		Three(
				new int[] { 2, 6, 13, 16, 21, 25, 30, 32, 34 } ),
		Four(
				new int[] { 0, 4, 7, 9, 12, 17, 20, 24, 27 } );

		private int[] idxs;

		private Sandorf( int[] idxs ) {
			this.idxs = idxs;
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
