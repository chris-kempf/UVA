package com.kempf.uva787;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.util.StringTokenizer;

class Main {
	private static final int EOF = -100000000;
	private static final int END_CASE = -999999;
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] nums = new int[ 100 ];
		boolean done = false;

		while ( !done ) {
			int idx = 0;
			int next;

			while ( true ) {
				next = reader.nextInt();

				if ( next == EOF ) {
					done = true;
					break;
				}

				if ( next != END_CASE ) {
					nums[idx++] = next;
				} else {
					break;
				}
			}

			if ( !done ) {
				solve( nums, idx );
			}
		}

		System.out.print( buffer );
	}

	private void solve( int[] nums, int N ) {
		BigInteger best = BigInteger.valueOf( nums[0] );

		for ( int start = 0; start < N; ++start ) {
			BigInteger cur = BigInteger.valueOf( nums[start] );

			if ( cur.compareTo( best ) > 0 ) {
				best = cur;
			}
			
			for ( int j = start + 1; j < N; ++j ) {
				cur = cur.multiply( BigInteger.valueOf( nums[j] ) );

				if ( cur.compareTo( best ) > 0 ) {
					best = cur;
				}
			}
		}

		buffer.append( best ).append( '\n' );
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
				return EOF;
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
