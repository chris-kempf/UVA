package com.kempf.algo.worldcode.dojo.fun;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			int[] A = new int[ N ];
			int[] B = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				A[n] = reader.nextInt();
			}
			for ( int n = 0; n < N; ++n ) {
				B[n] = reader.nextInt();
			}

			Move[] ams = new Move[ N ];
			Move[] bms = new Move[ N ];
			for ( int n = 0; n < N; ++n ) {
				ams[n] = new Move( n, A[n] - B[n], A[n] );
				bms[n] = new Move( n, B[n] - A[n], B[n] );
			}

			Arrays.sort( ams );
			Arrays.sort( bms );
			int as = 0;
			int bs = 0;

			boolean[] used = new boolean[ N ];
			int aidx = 0;
			int bidx = 0;
			for ( int r = 0; r < N; ++r ) {
				if ( r % 2 == 0 ) {
					while ( used[ams[aidx].idx] ) {
						++aidx;
					}

					as += A[ams[aidx].idx];
					used[ams[aidx].idx] = true;
				} else {
					while ( used[bms[bidx].idx] ) {
						++bidx;
					}

					bs += B[bms[bidx].idx];
					used[bms[bidx].idx] = true;
				}
			}

			if ( as > bs ) {
				buffer.append( "First\n" );
			} else if ( bs > as ) {
				buffer.append( "Second\n" );
			} else {
				buffer.append( "Tie\n" );
			}
		}
		System.out.print( buffer );
	}

	private static class Move implements Comparable<Move> {
		private int idx;
		private int dif;
		private int pts;

		public Move( int idx, int dif, int pts ) {
			this.idx = idx;
			this.dif = Math.abs( dif );
			this.pts = pts;
		}

		@Override
		public int compareTo( Move o ) {
			int d = o.dif - dif;

			if ( d != 0 ) {
				return d;
			}

			return o.pts - pts;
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
		new Solution().solve();
	}

}
