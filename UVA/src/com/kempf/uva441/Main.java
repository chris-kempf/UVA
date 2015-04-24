package com.kempf.uva441;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int n;
		int[] nums = new int[ 13 ];
		int caseCount = 0;

		while ( ( n = reader.nextInt() ) != 0 ) {
			if ( caseCount > 0 ) {
				System.out.println();
			}

			for ( int i = 0; i < n; ++i ) {
				nums[i] = reader.nextInt();
			}

			for ( int a = 0; a < n - 5; ++a ) {
				for ( int b = a + 1; b < n - 4; ++b ) {
					for ( int c = b + 1; c < n - 3; ++c ) {
						for ( int d = c + 1; d < n - 2; ++d ) {
							for ( int e = d + 1; e < n - 1; ++e ) {
								for ( int f = e + 1; f < n; ++f ) {
									System.out.println( String.format( "%d %d %d %d %d %d", nums[a], nums[b], nums[c], nums[d], nums[e], nums[f] ) );
								}
							}
						}
					}
				}
			}

			++caseCount;
		}
	}

	static class InputReader {
		private BufferedReader reader;
		private StringTokenizer tokenizer;

		public InputReader( InputStream stream ) {
			reader = new BufferedReader( new InputStreamReader( stream ) );
			tokenizer = null;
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

	public static void main( String args[] ) {
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
