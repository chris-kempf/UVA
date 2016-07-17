package com.kempf.algo.worldcode.dojo.richie;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int K = reader.nextInt();
		char[] pal = reader.readln().trim().toCharArray();
		boolean[] changed = new boolean[ N ];

		int half = N / 2;
		int eidx = N - 1;
		for ( int i = 0; i < half; ++i ) {
			if ( pal[i] != pal[eidx] ) {
				if ( pal[i] > pal[eidx] ) {
					pal[eidx] = pal[i];
					changed[eidx] = true;
				} else {
					pal[i] = pal[eidx];
					changed[i] = true;
				}

				--K;
			}

			--eidx;
		}

		eidx = N - 1;
		for ( int i = 0; i <= half && K > 0; ++i ) {
			if ( pal[i] != '9' && ks( changed, i, eidx ) <= K ) {
				pal[i] = '9';
				if ( !changed[i] ) {
					--K;
				}

				if ( i != eidx ) {
					pal[eidx] = '9';
					if ( !changed[eidx] ) {
						--K;
					}
				}
			}

			--eidx;
		}

		if ( K < 0 ) {
			System.out.println( -1 );
		} else {
			System.out.println( new String( pal ) );
		}
	}

	private int ks( boolean[] changed, int i, int j ) {
		if ( i == j ) {
			if ( changed[i] ) {
				return 0;
			} else {
				return 1;
			}
		} else if ( changed[i] && changed[j] ) {
			return 0;
		} else if ( changed[i] || changed[j] ) {
			return 1;
		} else {
			return 2;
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
