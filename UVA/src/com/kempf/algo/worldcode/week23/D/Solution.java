package com.kempf.algo.worldcode.week23.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
//	private static final long MOD = 1000000007;

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		String s = reader.readln().trim();
		int m = reader.nextInt();
		int t = longestRepeat( s );

		System.out.println( m / t );
	}

	private int longestRepeat( String s ) {
		int best = s.length();
		int L = s.length();
		List<Integer> facts = factors( s.length() );

		for ( int len : facts ) {
			if ( len < best ) {
				String sub = s.substring( 0, len );

				int next = sub.length();
				while ( next != -1 && next < L ) {
					int nextSpot = s.indexOf( sub, next );
					if ( nextSpot == next ) {
						next += len;
					} else {
						next = -1;
					}
				}

				if ( next == L ) {
					best = len;
				}
			}
		}

		return best;
	}

	private List<Integer> factors( int N ) {
		List<Integer> facts = new ArrayList<Integer>();
		facts.add( 1 );
		facts.add( N );

		int max = (int) Math.ceil( Math.sqrt( N ) );
		for ( int f = 2; f <= max; ++f ) {
			if ( N % f == 0 ) {
				facts.add( f );
				facts.add( N / f );
			}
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
