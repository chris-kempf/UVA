package com.kempf.uva.seg;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

class Main {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		System.out.print( buffer );
	}

	protected static class SegmentTree {
		private int[] tree;
		private int firstLeafIdx;

		public SegmentTree( int N ) {
			int nextPow = (int) Math.round( Math.ceil( Math.log( N ) / Math.log( 2 ) ) );
			int leaves = (int) Math.pow( 2, nextPow );
			firstLeafIdx = leaves;
			tree = new int[ leaves * 2 ];
		}

		public void setLeaf( int idx, int val ) {
			tree[idx + firstLeafIdx] = val;
		}

		public void updateAll() {
			int start = firstLeafIdx;

			while ( start > 0 ) {
               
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
		new Main().solve();
	}

}
