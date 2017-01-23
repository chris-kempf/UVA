package com.kempf.algo.worldcode.euler5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		int[] ds = load();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			buffer.append( ds[N] ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] load() {
		int[] ds = new int[ 41 ];
		ds[1] = 1;

		int[] facts = new int[ 41 ];

		for ( int i = 2; i < 41; ++i ) {
			combine( facts, facts( i ) );
			int best = 1;

			for ( int j = 2; j < 41; ++j ) {
				if ( facts[j] > 0 ) {
					best *= Math.pow( j, facts[j] );
				}
			}

			ds[i] = best;
		}

		return ds;
	}

	private void combine( int[] existing, int[] newFacts ) {
		for ( int i = 2; i < existing.length; ++i ) {
			existing[i] = Math.max( newFacts[i], existing[i] );
		}
	}

	private int[] facts( int N ) {
		int[] f = new int[ 41 ];

		while ( N > 1 ) {
			boolean divided = true;

			while ( divided ) {
				divided = false;

				for ( int i = 2; i <= N; ++i ) {
					if ( N % i == 0 ) {
						++f[i];
						N /= i;
						divided = true;
						break;
					}
				}
			}
		}

		return f;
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
