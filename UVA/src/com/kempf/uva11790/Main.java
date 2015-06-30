package com.kempf.uva11790;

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
			int[] heights = new int[ N ];
			int[] widths = new int[ N ];

			for ( int j = 0; j < N; ++j ) {
				heights[j] = reader.nextInt();
			}

			for ( int j = 0; j < N; ++j ) {
				widths[j] = reader.nextInt();
			}

			int inc = maxSkyline( heights, widths, N, SeqDirection.Inc );
			int dec = maxSkyline( heights, widths, N, SeqDirection.Dec );

			if ( inc >= dec ) {
				System.out.println( String.format( "Case %d. Increasing (%d). Decreasing (%d).", i, inc, dec ) );
			} else {
				System.out.println( String.format( "Case %d. Decreasing (%d). Increasing (%d).", i, dec, inc ) );
			}
		}
	}

	private int maxSkyline( int[] X, int[] widths, int N, SeqDirection dir ) {
		int[] maxLen = new int[ N ];
		maxLen[0] = widths[0];
		int maxWidth = widths[0];

		for ( int i = 1; i < N; ++i ) {
			int maxEndingHere = widths[i];

			for ( int j = 0; j < i; ++j ) {
				if ( dir.isPredecessor( X[j], X[i] ) ) {
					int next = maxLen[j] + widths[i];

					if ( next > maxEndingHere ) {
						maxEndingHere = next;
					}
				}
			}

			maxLen[i] = maxEndingHere;
			if ( maxEndingHere > maxWidth ) {
				maxWidth = maxEndingHere;
			}
		}

		return maxWidth;
	}

	private static enum SeqDirection {
		Inc() {
			public boolean isPredecessor( int candidate, int target ) {
				return candidate < target;
			}
		},
		Dec() {
			public boolean isPredecessor( int candidate, int target ) {
				return candidate > target;
			}
		};

		public abstract boolean isPredecessor( int candidate, int target );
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
