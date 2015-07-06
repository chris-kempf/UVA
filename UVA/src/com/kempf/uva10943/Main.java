package com.kempf.uva10943;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {
	private static final int MIL = 1000000;

	private int[][] memo;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );

		while ( true ) {
			int N = reader.nextInt();
			int K = reader.nextInt();

			if ( N == 0 && K == 0 ) {
				break;
			}

			memo = new int[ K + 1 ][ N + 1 ];
			for ( int i = 0; i <= K; ++i ) {
				Arrays.fill( memo[i], -1 );
			}

			System.out.println( add( 0, N, K ) );
		}
	}

	private int add( int i, int rem, int K ) {
		rem %= MIL;
		if ( rem < 0 ) {
			return 0;
		}

		if ( i == K && rem == 0 ) {
			return 1;
		}

		if ( i == K && rem != 0 ) {
			return 0;
		}

		if ( memo[i][rem] != -1 ) {
			return memo[i][rem];
		}

		int ans = 0;
		for ( int j = 0; j <= rem; ++j ) {
			ans += add( i + 1, rem - j, K ) % MIL;
		}

		return memo[i][rem] = ans % MIL;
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
