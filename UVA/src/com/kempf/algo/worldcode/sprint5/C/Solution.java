package com.kempf.algo.worldcode.sprint5.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		char[] p = reader.readln().trim().toCharArray();
		int[] lasts = new int[ 26 ];
		Arrays.fill( lasts, -1 );
		int[][] cts = new int[ 26 ][ p.length ];
		int[] jumps = new int[ p.length ];

		for ( int i = 0; i < p.length; ++i ) {
			int idx = p[i] - 'a';

			int count = 1;
			if ( lasts[idx] != -1 ) {
				count = cts[idx][lasts[idx]] + 1;
			}

			jumps[i] = lasts[idx];
			lasts[idx] = i;
			cts[idx][i] = count;
		}

		extendCounts( cts );
		long[] f = facts( p.length );
		long ans = 0;
		for ( int i = 0; i < p.length - 3; ++i ) {
			int letterIdx = p[i] - 'a';
			int last = lasts[letterIdx];

			while ( last > i + 2 ) {
				for ( int midLetter = 0; midLetter < 26; ++midLetter ) {
					int midLetterCt = cts[midLetter][last] - cts[midLetter][i];
					if ( midLetter == letterIdx ) {
						--midLetterCt;
					}

					if ( midLetterCt >= 2 ) {
						ans += f[midLetterCt] / ( 2 * f[midLetterCt - 2] );
						ans %= MOD;
					}
				}

				last = jumps[last];
			}
		}

		System.out.println( ans );
	}

	private void extendCounts( int[][] cts ) {
		for ( int i = 0; i < cts.length; ++i ) {
			for ( int j = 1; j < cts[i].length; ++j ) {
				if ( cts[i][j] == 0 ) {
					cts[i][j] = cts[i][j - 1];
				}
			}
		}
	}

	private long[] facts( int f ) {
		long[] facts = new long[ f + 1 ];
		facts[0] = 1;
		facts[1] = 1;

		for ( int i = 2; i <= f; ++i ) {
			facts[i] = ( facts[i - 1] * i ) % MOD;
		}

		return facts;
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
