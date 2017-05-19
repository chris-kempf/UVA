package com.kempf.algo.worldcode.woc31.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution2 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			int[] ns = pips( reader, N );

			int turns = 0;
			int run = 0;
			int removable1s = 0;

			for ( int n = 0; n < N; ++n ) {
				if ( ns[n] == 1 ) {
					if ( n < N - 1 && ns[n + 1] == 0 ) {
						run += 2;
					}

					if ( run - 2 > 0 ) {
						++removable1s;
						turns += ( run - 2 );
					}

					run = 0;
				} else {
					++run;
				}
			}

			if ( run - 2 > 0 ) {
				turns += ( run - 2 );
			}

			if ( removable1s > 0 ) {
				turns += removable1s - 1;
			}
			buffer.append( turns % 2 == 0 ? "Bob" : "Alice" ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int[] pips( InputReader reader, int N ) {
		int[] ns = new int[ N ];

		for ( int i = 0; i < N; ++i ) {
			ns[i] = reader.nextInt();
		}

		return ns;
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
