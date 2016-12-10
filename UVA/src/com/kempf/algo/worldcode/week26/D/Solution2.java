package com.kempf.algo.worldcode.week26.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution2 {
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

		int m = reader.nextInt();
		hmin = reader.nextInt();
		hmax = reader.nextInt();

		List<Interval> cuts = cut();

		for ( Interval cut : cuts ) {
			long start = start( cut, m );

			if ( start != Long.MAX_VALUE ) {
				System.out.println( start );
				break;
			}
		}
	}

	private long start( Interval cut, int m ) {

		return Long.MAX_VALUE;
	}

	private List<Interval> cut() {
		List<Interval> inty = new ArrayList<Interval>();

		int left = 0;
		for ( int right = 1; right < N; ++right ) {
			int dist = ns[right] - ns[right - 1];

			if ( dist < hmin || dist > hmax ) {
				inty.add( new Interval( left, right - 1 ) );
				left = right;
			}
		}

		inty.add( new Interval( left, N - 1 ) );
		return inty;
	}

	private class Interval {
		private int sidx;
		private int eidx;

		public Interval( int sidx, int eidx ) {
			this.sidx = sidx;
			this.eidx = eidx;
		}

		public boolean canExtendRight() {
			return eidx == N - 1 || ns[eidx + 1] - ns[eidx] >= hmin;
		}

		public boolean canExtendLeft() {
			return sidx == 0 || ns[sidx] - ns[sidx - 1] >= hmin;
		}

		public int len() {
			return ns[eidx] - ns[sidx];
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
		new Solution2().solve();
	}

}
