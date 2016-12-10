package com.kempf.algo.worldcode.week26.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution3 {
	private static final int BIL = 1000000001;
	private int N;
	private int[] ns;
	private int hmin;
	private int hmax;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		N = reader.nextInt();
		ns = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		int M = reader.nextInt();
		hmin = reader.nextInt();
		hmax = reader.nextInt();

	}

	private int start( int M ) {
		int lidx = 0;
		int total = 0;
		int x = ns[0];

		for ( int ridx = 0; ridx < N; ++ridx ) {
			if ( canExtendLeft( ridx ) ) {
				int span = total + extendLeft( ridx );

			}

			if ( canExtendRight( ridx ) ) {
				int excess = total + extendRight( ridx );
			}

			x = ns[ridx];
		}

		return 0;
	}

	public int extendRight( int idx ) {
		if ( idx == N - 1 ) {
			return hmax;
		}

		return Math.max( ns[idx + 1] - ns[idx], hmax );
	}

	public int extendLeft( int idx ) {
		if ( idx == 0 ) {
			return hmax;
		}

		return Math.max( ns[idx] - ns[idx - 1], hmax );
	}

	public boolean canExtendRight( int idx ) {
		return idx == N - 1 || ns[idx + 1] - ns[idx] >= hmin;
	}

	public boolean canExtendLeft( int idx ) {
		return idx == 0 || ns[idx] - ns[idx - 1] >= hmin;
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
		new Solution3().solve();
	}

}
