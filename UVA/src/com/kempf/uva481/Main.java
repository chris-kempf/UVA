package com.kempf.uva481;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Stack;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		int[] nums = new int[ 1000000 ];
		String input;
		int idx = 0;

		while ( ( input = Main.readln() ) != null ) {
			if ( "#".equals( input ) ) {
				break;
			}

			nums[idx++] = Integer.parseInt( input.trim() );
		}

		lis( nums, idx );
	}

	private void lis( int[] X, int N ) {
		int[] lisLen = new int[ N ];
		int[] predecessors = new int[ N + 1 ];

		int L = 0;
		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j ≤ L
			// such that X[M[j]] < X[i]
			int lo = 1;
			int hi = L;
			while ( lo <= hi ) {
				int mid = ( lo + hi ) / 2;
				if ( X[predecessors[mid]] < X[i] ) {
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
			lisLen[i] = predecessors[newL - 1];
			predecessors[newL] = i;

			if ( newL > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newL;
			}
		}
		// Reconstruct the longest increasing subsequence
		Stack<Integer> lis = new Stack<Integer>();
		int k = predecessors[L];
		for ( int i = 0; i < L; ++i ) {
			lis.push( X[k] );
			k = lisLen[k];
		}

		System.out.println( L );
		System.out.println( '-' );
		while ( !lis.isEmpty() ) {
			System.out.println( lis.pop() );
		}
	}

	private static BufferedReader br = new BufferedReader( new InputStreamReader( System.in ), 65536 );

	static String readln() throws IOException {
		return br.readLine();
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
