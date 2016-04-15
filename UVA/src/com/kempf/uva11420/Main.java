package com.kempf.uva11420;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private long[][] memo;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int drawers = reader.nextInt();
			int sec = reader.nextInt();

			if ( drawers == -1 && sec == -1 ) {
				break;
			}

			memo = new long[ drawers + 1 ][ sec + 1 ];

			ways( drawers, sec, true );
			int ways = 0;
			for ( int i = 1; i <= sec; ++i ) {
				ways += memo[drawers][i];
			}
			buffer.append( ways ).append( '\n' );
			//			nway(n, s, pdl)  = nway(n-1, s, 0) + nway(n-1, s-1, 1)    if pdl=1
			//            = nway(n-1, s, 0) + nway(n-1, s, 1) if pdl =0
		}

		System.out.print( buffer );
	}

	public long ways( int totalDrawers, int sec, boolean locked ) {
		if ( totalDrawers < 1 || sec < 0 ) {
			return 0;
		}

		if ( memo[totalDrawers][sec] > 0 ) {
			return memo[totalDrawers][sec];
		}

		if ( locked && sec == 1 ) {
			return 1;
		}

		if ( locked ) {
			return memo[totalDrawers][sec] = ways( totalDrawers - 1, sec, false ) + ways( totalDrawers - 1, sec - 1, true );
		} else {
			return memo[totalDrawers][sec] = ways( totalDrawers - 1, sec, false ) + ways( totalDrawers - 1, sec, true );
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
