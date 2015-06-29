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

			int[] M = new int[ N ];
			int[] P = new int[ N ];
			int[] W = new int[ N ];
			int inc = maxSkyline( heights, widths, N, M, P, W, SeqDirection.Inc );
			int dec = maxSkyline( heights, widths, N, M, P, W, SeqDirection.Dec );
			
			if ( inc > dec ) {
				System.out.println( String.format( "Case %d. Increasing (%d). Decreasing (%d).", i, inc, dec ) );
			} else {
				System.out.println( String.format( "Case %d. Decreasing (%d). Increasing (%d).", i, dec, inc ) );
			}
		}
	}

	private int maxSkyline( int[] X, int[] widths, int N, int[] M, int[] P, int[] W, SeqDirection dir ) {
		int L = 0;

		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j <= L
			// such that X[M[j]] < X[i]
			int low = 1;
			int high = L;

			while ( low <= high ) {
				int mid = ( low + high ) / 2;

				if ( dir.isPredecessor( X[M[mid]], X[i] ) ) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}

			// After searching, lo is 1 greater than the
			// length of the longest prefix of X[i]
			int newL = low;

			P[i] = M[newL - 1];
			M[newL] = i;

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}

		int width = 0;
		int k = M[L];
		for ( int i = L - 1; i >= 0; --i ) {
			width += widths[k];
			k = P[k];
		}

		return width;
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
