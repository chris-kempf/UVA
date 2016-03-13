package com.kempf.uva10394;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main2 {
	private static int[] tpn;

	static {
		tpn = new int[ 100001 ];
		tpn[1] = -1;
		tpn[2] = 1;
		int tpidx = 3;

		for ( int n = 2; tpidx < tpn.length; ++n ) {
			if ( tpidx % 1000 == 0 ) {
				System.out.println( tpidx );
			}
			int t6 = n * 6;

			if ( isP( t6 - 1 ) && isP( t6 + 1 ) ) {
				tpn[tpidx++] = n;
			}
		}
	}

	private static boolean isP( int N ) {
		if ( N % 2 == 0 ) {
			return false;
		}

		int max = (int) Math.ceil( Math.sqrt( N ) );
		for ( int i = 3; i <= max; i += 2 ) {
			if ( N % i == 0 ) {
				return false;
			}
		}

		return true;
	}

	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int p;

		while ( ( p = reader.nextInt() ) != -1 ) {
			int sixid = tpn[p];

			if ( sixid == 1 ) {
				buffer.append( "(3, 5)\n" );
			} else {
				buffer.append( '(' ).append( 6 * sixid - 1 ).append( ", " ).append( 6 * sixid + 1 ).append( " )\n" );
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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
		new Main2().solve();
	}

}
