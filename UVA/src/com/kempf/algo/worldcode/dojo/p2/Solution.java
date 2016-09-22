package com.kempf.algo.worldcode.dojo.p2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );
	private boolean[] usedA;
	private int[] B;
	private int N;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			N = reader.nextInt();
			int k = reader.nextInt();

			int[] A = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				A[i] = reader.nextInt();
			}

			B = new int[ N ];
			for ( int i = 0; i < N; ++i ) {
				B[i] = reader.nextInt();
			}

			Arrays.sort( A );
			Arrays.sort( B );
			usedA = new boolean[ N ];

			boolean pos = true;
			for ( int n = 0; n < N; ++n ) {
				int targ = k - A[n];

				if ( targ <= 0 ) {
					if ( !smallest() ) {
						pos = false;
						break;
					}
				} else {
					if ( !smallest( targ ) ) {
						pos = false;
						break;
					}
				}
			}

			if ( pos ) {
				buffer.append( "YES\n" );
			} else {
				buffer.append( "NO\n" );
			}
		}

		System.out.print( buffer );
	}

	private boolean smallest( int need ) {
		int idx = Arrays.binarySearch( B, need );
		if ( idx < 0 ) {
			idx = -( idx + 1 );
		}

		if ( idx >= N ) {
			return false;
		}

		int cur = B[idx];
		while ( idx > 0 && B[idx] == cur ) {
			--idx;
		}

		for ( int i = idx; i < N; ++i ) {
			if ( !usedA[i] && B[i] >= need ) {
				usedA[i] = true;
				return true;
			}
		}

		return false;
	}

	private boolean smallest() {
		for ( int i = 0; i < N; ++i ) {
			if ( !usedA[i] ) {
				usedA[i] = true;
				return true;
			}
		}

		return false;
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
