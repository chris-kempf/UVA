package com.kempf.algo.worldcode.week26.G;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private double[] sin;
	private int N;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		N = reader.nextInt();
		sin = new double[ N + 1 ];

		for ( int n = 1; n <= N; ++n ) {
			sin[n] = Math.sin( n );
		}

		double[][] bests = new double[ 4 ][ N + 1 ];
		System.arraycopy( sin, 0, bests[1], 0, N + 1 );

		for ( int i = 2; i < 4; ++i ) {
			for ( int j = i; j <= N; ++j ) {
				double bestWithPrev = bests[i - 1][j];
				
			}
		}
		System.out.println( String.format( "%.9d", best( 0, 3 ) ) );
	}

	private double best( int used, int vars ) {
		if ( vars == 1 ) {
			double best = 0.0;
			for ( int i = 1; i <= used; ++i ) {
				if ( sin[i] > best ) {
					best = sin[i];
				}
			}

			return best;
		} else {

		}
		double best = 0;

		for ( int i = 1; i <= used; ++i ) {

		}

		return 0;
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
