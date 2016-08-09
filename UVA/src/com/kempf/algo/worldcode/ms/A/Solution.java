package com.kempf.algo.worldcode.ms.A;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int Q = reader.nextInt();
		int[] ps = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ps[n] = reader.nextInt();
		}

		for ( int q = 0; q < Q; ++q ) {
			int targ = reader.nextInt();
			lis( ps, N, targ );
		}

		System.out.print( buffer );
	}

	private void lis( int[] X, int N, int targ ) {
		int[] P = new int[ N ];
		int[] M = new int[ N + 1 ];
		int[] profits = new int[ N + 1 ];

		int L = 0;
		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j <= L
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

			if ( newL >= 2 ) {
				int plast = X[M[newL]];
				int ppen = X[P[M[newL]]];

				int profit = plast - ppen;
				int curprofit = profits[newL - 2];
				if ( profit + curprofit > profits[newL - 2] ) {
					profits[newL - 1] = profit + curprofit;

					if ( profits[newL - 1] >= targ ) {
						ans( d1( M, P, X, newL ), i + 1, X, targ );
						return;
					}
				}
			}

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}

		buffer.append( "-1\n" );
	}

	private void ans( int startDay, int endDay, int[] ps, int targ ) {
		int start = startDay - 1;
		int eval = ps[endDay - 1];

		for ( int s = start; s < endDay; ++s ) {
			if ( eval - ps[s] == targ ) {
				start = s + 1;
			}
		}

		buffer.append( start ).append( ' ' ).append( endDay ).append( '\n' );
	}

	private int d1( int[] M, int[] P, int[] X, int L ) {
		int k = M[L];

		for ( int i = L - 1; i >= 0; --i ) {
			if ( P[k] > 0 ) {
				k = P[k];
			}
		}

		return k + 1;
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
		}

		public long nextLong() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Long.parseLong( next );
		}

		public int nextInt() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Integer.parseInt( next );
		}
	}

	public static void main( String args[] ) throws IOException {
		new Solution().solve();
	}

}
