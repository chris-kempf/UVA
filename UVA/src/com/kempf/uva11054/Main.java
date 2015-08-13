package com.kempf.uva11054;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int N;
		long[] wines = new long[ 100000 ];

		while ( ( N = reader.nextInt() ) != 0 ) {
			for ( int i = 0; i < N; ++i ) {
				wines[i] = reader.nextInt();
			}

			long moved = 0;
			long backlog = 0;
			for ( int i = 0; i < N; ++i ) {
				if ( wines[i] > 0 ) {
					if ( backlog < 0 ) {
						long totalBackfillAmt = Math.min( -backlog, wines[i] );
						backlog += totalBackfillAmt;
						wines[i] -= totalBackfillAmt;

						int previdx = i - 1;
						while ( totalBackfillAmt > 0 ) {
							moved += totalBackfillAmt;
							long need = wines[previdx];

							if ( need < 0 ) {
								long totalFill = Math.min( -need, totalBackfillAmt );
								totalBackfillAmt -= totalFill;
								wines[previdx] += totalFill;
							}

							--previdx;
						}
					}

					moved += wines[i];
					wines[i + 1] += wines[i];
					wines[i] = 0;
				} else {
					backlog += wines[i];
				}
			}

			System.out.println( moved );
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
