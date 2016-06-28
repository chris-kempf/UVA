package com.kempf.algo.worldcode.weekofcode21.tues;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		int K = reader.nextInt();
		Contest[] cs = new Contest[ N ];

		int luck = 0;
		for ( int i = 0; i < N; ++i ) {
			cs[i] = new Contest( reader.nextInt(), reader.nextInt() );
			if ( cs[i].T == 0 ) {
				luck += cs[i].L;
			}
		}

		Arrays.sort( cs );

		for ( int i = 0; i < N; ++i ) {
			if ( i < K && cs[i].T == 1 ) {
				luck += cs[i].L;
			} else if ( cs[i].T == 1 ) {
				luck -= cs[i].L;
			}
		}

		System.out.println( luck );
	}

	private static class Contest implements Comparable<Contest> {
		private int L;
		private int T;

		public Contest( int l, int t ) {
			L = l;
			T = t;
		}

		@Override
		public int compareTo( Contest o ) {
			if ( T == 1 && o.T == 0 ) {
				return -1;
			} else if ( T == 0 && o.T == 1 ) {
				return 1;
			} else {
				return o.L - L;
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
		new Solution().solve();
	}

}
