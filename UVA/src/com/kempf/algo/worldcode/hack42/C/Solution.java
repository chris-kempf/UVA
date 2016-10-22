package com.kempf.algo.worldcode.hack42.C;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String s = reader.readln().trim();

		int seat = 0;
		int end = s.length() - 1;
		if ( s.charAt( end ) == 'E' ) {
			seat = end;
		} else if ( s.charAt( 0 ) == 'E' ) {
			seat = 0;
		} else {
			int bestRun = 0;
			int run = 0;

			for ( int i = end; i > 0; --i ) {
				if ( s.charAt( i ) == 'E' ) {
					++run;
				} else {
					run = 0;
				}

				if ( run >= bestRun ) {
					bestRun = run;
					if ( run == 1 ) {
						seat = i;
					} else {
						seat = i + 1;
					}
				}
			}
		}

		System.out.println( seat );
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
