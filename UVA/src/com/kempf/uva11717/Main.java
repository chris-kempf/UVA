package com.kempf.uva11717;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			int N = reader.nextInt();
			int sleepInterval = reader.nextInt();
			int activationInterval = reader.nextInt();

			int[] ins = new int[ N ];
			for ( int j = 0; j < N; ++j ) {
				ins[j] = reader.nextInt();
			}

			int inactiveCount = 0;
			int missedIns = 0;
			int time = 0;

			for ( int j = 0; j < N; ++j ) {
				int insTime = ins[j];
				int dif = insTime - time;

				if ( dif >= sleepInterval ) {
					++inactiveCount;

					int ignoreUntilT = insTime + activationInterval;
					while ( j + 1 < N ) {
						if ( ins[j + 1] < ignoreUntilT ) {
							++missedIns;
							++j;
						} else {
							break;
						}
					}
					time = ignoreUntilT;
				} else {
					time = ins[j];
				}
			}

			System.out.println( String.format( "Case %d: %d %d", i, inactiveCount, missedIns ) );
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
