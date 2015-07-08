package com.kempf.uva11368;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Copy_2_of_Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();
		List<NestedDoll> dolls = new ArrayList<NestedDoll>( 20000 );
		int[] M = new int[ 20001 ];
		int[] P = new int[ 20000 ];

		for ( int i = 0; i < cases; ++i ) {
			int numDolls = reader.nextInt();

			for ( int j = 0; j < numDolls; ++j ) {
				dolls.add( new NestedDoll( reader.nextInt(), reader.nextInt() ) );
			}

			playWithDolls( dolls, P, M );
		}
	}

	private void putDollsTogether( List<NestedDoll> dolls ) {
		Collections.sort( dolls );
	}
	
	private void playWithDolls( List<NestedDoll> dolls, int[] P, int[] M ) {
		Collections.sort( dolls );
		int totalPos = 0;
		int maxLIS = dolls.size();

		while ( !dolls.isEmpty() ) {
			++totalPos;
			int N = dolls.size();
			int L = 0;

			for ( int i = 0; i < N; ++i ) {
				NestedDoll cur = dolls.get( i );
				int lo = 1;
				int hi = L;

				while ( lo <= hi ) {
					int mid = ( lo + hi ) / 2;
					if ( cur.fitsIn( dolls.get( M[mid] ) ) ) {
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
				P[i] = M[newL - 1];
				M[newL] = i;

				if ( newL > L ) {
					// If we found a subsequence longer than any we've
					// found yet, update L
					L = newL;
				}

				if ( L == maxLIS ) {
					break;
				}
			}

			maxLIS = L;
			int k = M[L];
			for ( int i = L - 1; i >= 0; --i ) {
				dolls.remove( dolls.get( k ) );
				k = P[k];
			}

			if ( maxLIS == 1 ) {
				totalPos += dolls.size();
				dolls.clear();
			}
		}

		System.out.println( totalPos );
	}

	private static class NestedDoll implements Comparable<NestedDoll> {
		private int w;
		private int h;

		public NestedDoll( int w, int h ) {
			this.w = w;
			this.h = h;
		}

		public boolean fitsIn( NestedDoll other ) {
			return h < other.h && w < other.w;
		}

		@Override
		public int compareTo( NestedDoll o ) {
			int dif = o.h - h;

			if ( dif != 0 ) {
				return dif;
			}

			return w - o.w;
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

	public static void main( String args[] ) {
		Copy_2_of_Main solver = new Copy_2_of_Main();

		try {
			solver.solve();
		} catch ( Throwable t ) {
			t.printStackTrace();
		}
	}

}
