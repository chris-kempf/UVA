package com.kempf.uva10534;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int LEN = 10001;
	private static final int[] ZS = new int[ LEN ];

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] nums = new int[ LEN ];
		int[] incy = new int[ LEN ];
		int[] decy = new int[ LEN ];
		int N;
		int prevN = 0;

		while ( ( N = reader.nextInt() ) != -1 ) {
			for ( int i = 0; i < N; ++i ) {
				nums[i] = reader.nextInt();
			}

			System.arraycopy( ZS, 0, incy, 0, prevN + 1 );
			System.arraycopy( ZS, 0, decy, 0, prevN + 1 );
			prevN = N;

			int longestWavio = 1;
			for ( int i = 1; i <= N; ++i ) {
				lis( nums, N, LisDirection.Inc, 0, incy, i );
				int highestPointIdx = incy[i];
				if ( highestPointIdx == 0 ) {
					continue;
				}

				lis( nums, N, LisDirection.Dec, highestPointIdx, decy, N );

				if ( decy[i] > 0 ) {
					longestWavio = 2 * ( i - 1 ) + 1;
				}
			}

			System.out.println( longestWavio );
		}
	}

	private void lis( int[] X, int N, LisDirection dir, int startIdx, int[] M, int cutOff ) {
		int L = 0;
		for ( int i = startIdx; i < cutOff; ++i ) {
			// Binary search for the largest positive j  L<=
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

			// The predecessor of X[i] is the last index of 
			// the subsequence of length newL-1
			M[newL] = i;

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}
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
		Main solver = new Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
