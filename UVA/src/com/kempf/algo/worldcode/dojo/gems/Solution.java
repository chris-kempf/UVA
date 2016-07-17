package com.kempf.algo.worldcode.dojo.gems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();

		Gem[] g = new Gem[ N ];
		for ( int n = 0; n < N; ++n ) {
			g[n] = new Gem( reader.readln().trim() );
		}

		int gs = 0;
		for ( int gid = 0; gid < 26; ++gid ) {
			boolean contains = true;

			for ( int n = 0; n < N; ++n ) {
				if ( !g[n].contains( gid ) ) {
					contains = false;
					break;
				}
			}

			if ( contains ) {
				++gs;
			}
		}

		System.out.println( gs );
	}

	private static class Gem {
		private int[] cts = new int[ 26 ];

		public Gem( String gem ) {
			for ( char c : gem.toCharArray() ) {
				++cts[c - 'a'];
			}
		}

		public boolean contains( int a ) {
			return cts[a] > 0;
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
