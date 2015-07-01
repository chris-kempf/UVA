package com.kempf.uva1196;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

class Main {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N;
		int[] M = new int[ 10001 ];

		while ( ( N = reader.nextInt() ) != 0 ) {
			Block[] blocks = new Block[ N ];

			for ( int i = 0; i < N; ++i ) {
				blocks[i] = new Block( reader.nextInt(), reader.nextInt() );
			}

			Arrays.sort( blocks );
			System.out.println( maxStack( blocks, N, M ) );
		}

		System.out.println( "*" );
	}

	private int maxStack( Block[] X, int N, int[] M ) {
		int L = 0;

		for ( int i = 0; i < N; ++i ) {
			// Binary search for the largest positive j <= L
			// such that X[M[j]] < X[i]
			int low = 1;
			int high = L;

			while ( low <= high ) {
				int mid = ( low + high ) / 2;

				if ( X[M[mid]].canStackOnTop( X[i] ) || X[i].canStackOnTop( X[M[mid]] ) ) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}

			// After searching, lo is 1 greater than the
			// length of the longest prefix of X[i]
			int newLen = low;

			// The predecessor of X[i] is the last index of 
			// the subsequence of length newL-1
			M[newLen] = i;

			if ( newLen > L ) {
				// If we found a subsequence longer than any we've
				// found yet, update L
				L = newLen;
			}
		}

		return L;
	}

	private static class Block implements Comparable<Block> {
		private int left;
		private int middle;

		public Block( int left, int middle ) {
			this.left = left;
			this.middle = middle;
		}

		public boolean canStackOnTop( Block top ) {
			return left <= top.left && middle <= top.middle;
		}

		@Override
		public int compareTo( Block o ) {
			int leftDif = o.left - left;

			if ( leftDif != 0 ) {
				return leftDif;
			}

			return o.middle - middle;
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
