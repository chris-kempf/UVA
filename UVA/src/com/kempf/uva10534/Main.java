package com.kempf.uva10534;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private static final int LEN = 10001;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int[] X = new int[ LEN ];
		int[] M = new int[ LEN ];
		int[] incy = new int[ LEN ];
		int[] decy = new int[ LEN ];
		int N;

		while ( true ) {
			N = reader.nextInt();
			if ( reader.eof ) {
				break;
			}

			for ( int i = 0; i < N; ++i ) {
				X[i] = reader.nextInt();
			}

			System.out.println( longestWavio( X, N, incy, decy, M ) );
		}
	}

	private int longestWavio( int[] X, int N, int[] incy, int[] decy, int[] M ) {
		int longestWavio = 1;
		inc( X, N, M, incy );
		dec( X, N, M, decy );

		for ( int i = 0; i < N; ++i ) {
			int max = Math.min( incy[i], decy[i] );
			int curWavio = 2 * max - 1;

			if ( curWavio > longestWavio ) {
				longestWavio = curWavio;
			}
		}

		return longestWavio;
	}

	private void dec( int[] X, int N, int[] M, int[] dec ) {
		int L = 0;

		for ( int i = N - 1; i >= 0; --i ) {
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

			int newL = low;
			M[newL] = i;
			dec[i] = newL;

			if ( newL > L ) {
				L = newL;
			}
		}
	}

	private void inc( int[] X, int N, int[] M, int[] inc ) {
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
			int currentLen = low;

			// The predecessor of X[i] is the last index of 
			// the subsequence of length newL-1
			M[currentLen] = i;
			inc[i] = currentLen;
			if ( currentLen > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = currentLen;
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
		private boolean eof = false;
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
				eof = true;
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
