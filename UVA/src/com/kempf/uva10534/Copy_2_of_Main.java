package com.kempf.uva10534;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Copy_2_of_Main {
	private static final int LEN = 10001;

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int[] X = new int[ LEN ];
		int[] incy = new int[ LEN ];
		int[] decy = new int[ LEN ];
		int N;

		while ( ( N = reader.nextInt() ) != -1 ) {
			for ( int i = 0; i < N; ++i ) {
				X[i] = reader.nextInt();
			}

			System.out.println( longestWavio( X, N, incy, decy ) );
		}
	}

	private int longestWavio( int[] X, int N, int[] M, int[] decy ) {
		int L = 0;
		int longestWavio = 1;
		int maxDecy = maxL( X, N, decy, LisDirection.Dec );
		int maxIncy = maxL( X, N, M, LisDirection.Inc );
		int maxPossibleWavio = Math.min( maxDecy, maxIncy ) * 2 - 1;

		for ( int i = 0; i < N; ++i ) {
			int low = 1;
			int high = L;

			while ( low <= high ) {
				int mid = ( low + high ) / 2;

				if ( LisDirection.Inc.isPredecessor( X[M[mid]], X[i] ) ) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}

			int newLen = low;
			if ( 2 * newLen - 1 > longestWavio && newLen >= 2 && i + newLen <= N ) {
				if ( decreasingSeqStartingAtIdxOfAtLeastLength( X, i, newLen, decy, N ) ) {
					longestWavio = 2 * newLen - 1;
				}
			}

			M[newLen] = i;
			if ( newLen > L ) {
				L = newLen;
			}

			if ( longestWavio == maxPossibleWavio ) {
				return longestWavio;
			}
		}

		return longestWavio;
	}

	private boolean decreasingSeqStartingAtIdxOfAtLeastLength( int[] X, int startIdx, int len, int[] M, int N ) {
		int L = 0;

		for ( int i = startIdx; i < N; ++i ) {
			int low = 1;
			int high = L;

			while ( low <= high ) {
				int mid = ( low + high ) / 2;

				if ( LisDirection.Dec.isPredecessor( X[M[mid]], X[i] ) ) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}

			int newL = low;
			M[newL] = i;

			if ( newL > L ) {
				L = newL;
			}

			if ( newL >= len ) {
				return true;
			}
		}

		return false;
	}

	private int maxL( int[] X, int N, int[] M, LisDirection dir ) {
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

			// The predecessor of X[i] is the last index of 
			// the subsequence of length newL-1
			M[newL] = i;

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}

		return L;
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
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
