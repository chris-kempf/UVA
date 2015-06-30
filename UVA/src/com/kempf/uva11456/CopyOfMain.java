package com.kempf.uva11456;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class CopyOfMain {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		int[] X = new int[ 2000 ];
		int[] M = new int[ 2001 ];

		for ( int i = 0; i < cases; ++i ) {
			int N = reader.nextInt();

			//			for ( int j = N - 1; j >= 0; --j ) {
			//				X[j] = reader.nextInt();
			//			}

			for ( int j = 0; j < N; ++j ) {
				X[j] = reader.nextInt();
			}

			System.out.println( longestTrain( X, M, N ) );
		}
	}

	private int longestTrain( int[] X, int[] M, int N ) {
		int L = 0;
		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j  L<=
			// such that X[M[j]] < X[i]
			int lo = 1;
			int hi = L;
			while ( lo <= hi ) {
				int mid = ( lo + hi ) / 2;
				if ( SeqDirection.Dec.isPredecessor( X[M[mid]], X[i] ) ) {
					lo = mid + 1;
				} else {
					hi = mid - 1;
				}
			}
			// After searching, lo is 1 greater than the
			// length of the longest prefix of X[i]
			int newL = lo;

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

	public static void main( String args[] ) {
		CopyOfMain solver = new CopyOfMain();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
