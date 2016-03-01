package com.kempf.uva1726;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private static final int CORRECT_LEAKED = 0;
	private static final int CORRECT_UNLEAKED = 1;
	private static final int WRONG_UNLEAKED = 2;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int[][] ans = new int[ 3 ][ 10 ];

			int Q = reader.nextInt();
			for ( int j = 0; j < Q; ++j ) {
				int d = reader.nextInt() - 1;
				boolean leaked = reader.nextInt() == 1;
				boolean correct = reader.next().toLowerCase().equals( "c" );

				if ( leaked && correct ) {
					++ans[CORRECT_LEAKED][d];
				} else if ( !leaked && correct ) {
					++ans[CORRECT_UNLEAKED][d];
				} else if ( !leaked && !correct ) {
					++ans[WRONG_UNLEAKED][d];
				}
			}

			buffer.append( suspicious( ans ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int suspicious( int[][] ans ) {
		int s = 0;

		for ( int d = 0; d < 10; ++d ) {
			if ( ans[CORRECT_LEAKED][d] > 0 ) {
				int mult = ans[CORRECT_LEAKED][d];

				for ( int dp = 0; dp < d; ++dp ) {
					s += ans[WRONG_UNLEAKED][dp] * mult;
				}
			}
		}

		return s;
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
		Main solver = new Main();
		solver.solve();
	}

}
