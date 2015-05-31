package com.kempf.algo.dp;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class StandardLIS {

	public void solve() {
		InputReader reader = new InputReader( System.in );
		int len = reader.nextInt();
		int[] seq = new int[ len ];

		for ( int i = 0; i < len; ++i ) {
			seq[i] = reader.nextInt();
		}

		int[] lis = lis( seq, len );
		System.out.println( lis.length );
		for ( int i = 0; i < lis.length; ++i ) {
			System.out.print( lis[i] + " " );
		}
	}

	private int[] lis( int[] X, int N ) {
		int[] P = new int[ N ];
		int[] M = new int[ N + 1 ];

		int L = 0;
		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j  L<=
			// such that X[M[j]] < X[i]
			int low = 1;
			int high = L;

			while ( low <= high ) {
				int mid = ( low + high ) / 2;

				if ( X[M[mid]] < X[i] ) {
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
			P[i] = M[newL - 1];
			M[newL] = i;

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}
		// Reconstruct the longest increasing subsequence
		int[] S = new int[ L ];
		int k = M[L];
		for ( int i = L - 1; i >= 0; --i ) {
			S[i] = X[k];
			k = P[k];
		}

		return S;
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
		StandardLIS lis = new StandardLIS();

		try {
			lis.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
