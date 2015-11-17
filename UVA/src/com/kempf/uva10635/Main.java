package com.kempf.uva10635;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

class Main {
	private static int MAX_NN = 250 * 250 + 2;
	private int[] ps = new int[ MAX_NN ];
	private int[] qs = new int[ MAX_NN ];
	private Map<Integer, Integer> pToIdx = new HashMap<Integer, Integer>();
	private StringBuilder buffer = new StringBuilder( 8096 );

	void solve() throws IOException {
		FastIntInputReader reader = new FastIntInputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 1; i <= cases; ++i ) {
			reader.nextInt();
			int pmoves = reader.nextInt() + 1;
			int qmoves = reader.nextInt() + 1;

			loadJumps( reader, pmoves, qmoves );
			lis( i, qs, qmoves );
		}

		System.out.print( buffer );
	}

	private void lis( int caseid, int[] X, int N ) {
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

		buffer.append( "Case " ).append( caseid ).append( ": " ).append( L ).append( '\n' );
	}

	private void loadJumps( FastIntInputReader reader, int np, int nq ) throws IOException {
		pToIdx.clear();

		for ( int i = 0; i < np; ++i ) {
			ps[i] = reader.nextInt();
			pToIdx.put( ps[i], i );
		}

		for ( int i = 0; i < nq; ++i ) {
			Integer idx = pToIdx.get( reader.nextInt() );

			if ( idx == null ) {
				qs[i] = -1;
			} else {
				qs[i] = idx;
			}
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

		public double nextDouble() {
			String next = next();

			if ( next == null ) {
				return -1;
			}

			return Double.parseDouble( next );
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
