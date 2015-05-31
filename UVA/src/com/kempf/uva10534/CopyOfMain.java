package com.kempf.uva10534;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {
	private static final int LEN = 20;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] nums = new int[ LEN ];
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			for ( int i = 0; i < N; ++i ) {
				nums[i] = reader.nextInt();
			}

			int[] incy = lis( nums, N, LisDirection.Inc );
			int[] decy = lis( nums, N, LisDirection.Dec );

			int longestWavio = 1;
			for ( int i = 0; i < N; ++i ) {
				int wavioEndIdx = i + incy[i] - 1;

				if ( wavioEndIdx < N ) {
					if ( incy[i] == decy[wavioEndIdx] ) {
						int wavio = incy[i] * 2 - 1;

						if ( wavio > longestWavio ) {
							longestWavio = wavio;
						}
					}
				}
			}

			System.out.println( longestWavio );
		}
	}

	private int[] lis( int[] X, int N, LisDirection dir ) {
		int[] lisLens = new int[ N ];
		int[] lens = new int[ N + 1 ];
		int[] preds = new int[ N ];

		int L = 0;
		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j ≤ L
			// such that X[M[j]] < X[i]
			int lo = 1;
			int hi = L;
			while ( lo <= hi ) {
				int mid = ( lo + hi ) / 2;

				if ( dir.isPredecessor( X[lens[mid]], X[i] ) ) {
					lo = mid + 1;
				} else {
					hi = mid - 1;
				}
			}

			// After searching, lo is 1 greater than the
			// length of the longest prefix of X[i]
			int lenEndingHere = lo;

			// The predecessor of X[i] is the last index of 
			// the subsequence of length newL-1
			preds[i] = lens[lenEndingHere - 1];
			lens[lenEndingHere] = i;
			lisLens[i] = lenEndingHere;

			if ( lenEndingHere > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = lenEndingHere;
			}
		}

		return lisLens;
	}

	private static enum LisDirection {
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
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
