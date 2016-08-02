package com.kempf.algo.worldcode.dojo.qs2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int[] ns = new int[ N ];

		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		qs( ns, 0, N );
		System.out.print( buffer );
	}

	private void qs( int[] ns, int lo, int hi ) {
		if ( lo < hi ) {
			int p = partition( ns, lo, hi );
			qs( ns, lo, p );
			qs( ns, p + 1, hi );
		}

		if ( hi - lo > 1 ) {
			for ( int i = lo; i < hi; ++i ) {
				if ( i != lo ) {
					buffer.append( ' ' );
				}

				buffer.append( ns[i] );
			}

			buffer.append( '\n' );
		}
	}

	private int partition( int[] ns, int lo, int hi ) {
		int pivot = ns[lo];
		int[] los = new int[ hi - lo + 1 ];
		int[] his = new int[ hi - lo - +1 ];

		int lidx = 0;
		int hidx = 0;
		for ( int n = lo + 1; n < hi; ++n ) {
			if ( ns[n] > pivot ) {
				his[hidx++] = ns[n];
			} else {
				los[lidx++] = ns[n];
			}
		}

		for ( int k = 0; k < lidx; ++k ) {
			ns[lo + k] = los[k];
		}

		ns[lo + lidx] = pivot;
		for ( int k = 0; k < hidx; ++k ) {
			ns[lo + lidx + 1 + k] = his[k];
		}

		return lo + lidx;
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
