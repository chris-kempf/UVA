package com.kempf.uva12951;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder aux = new StringBuilder( 128 );
	private StringBuilder buffer = new StringBuilder( 16384 );

	private int[] prices = new int[ 200001 ];
	private int[] deltas = new int[ 200001 ];

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		while ( true ) {
			int days = reader.nextInt();

			if ( days == -1 ) {
				break;
			}

			int cost = reader.nextInt();

			for ( int i = 0; i < days; ++i ) {
				prices[i] = reader.nextInt();
			}

			int profits = 0;
			if ( days == 1 ) {
				buffer.append( "0\n" );
			} else {
				int runStart = prices[0];
				RunDir dir = RunDir.Flat;

				for ( int i = 1; i < days; ++i ) {
					int delta = prices[i] - prices[i - 1];

					if ( delta < 0 && dir == RunDir.Inc ) {
                          
					}
				}
			}
		}

		System.out.print( buffer );
	}

	private static enum RunDir {
		Inc,
		Dec,
		Flat;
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
