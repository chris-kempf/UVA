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
		StringBuilder buffer = new StringBuilder( 8096 );
		InputReader reader = new InputReader( System.in );
		int[] X = new int[ LEN ];
		int[] incy = new int[ LEN ];
		int[] decy = new int[ LEN ];
		int N;
		int prevN = 0;

		while ( ( N = reader.nextInt() ) != -1 ) {
			for ( int i = 0; i < N; ++i ) {
				X[i] = reader.nextInt();
			}

			System.arraycopy( ZS, 0, incy, 0, prevN + 1 );
			System.arraycopy( ZS, 0, decy, 0, prevN + 1 );
			prevN = N;
			buffer.append( longestWavio( X, N, incy, decy ) ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int longestWavio( int[] X, int N, int[] M, int[] decy ) {
		int L = 0;
		int longestWavio = 1;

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
			if ( newLen >= 2 && 2 * newLen - 1 > longestWavio ) {
				System.arraycopy( ZS, 0, decy, 0, newLen );

				if ( decreasingSeqStartingAtIdxOfAtLeastLength( X, i, newLen, decy, N ) ) {
					longestWavio = 2 * newLen - 1;
				}
			}

			M[newLen] = i;
			if ( newLen > L ) {
				L = newLen;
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
