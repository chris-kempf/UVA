package com.kempf.algo.worldcode.euler4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int T = reader.nextInt();
		Integer[] ps = pals();
		Arrays.sort( ps );

		for ( int t = 0; t < T; ++t ) {
			int N = reader.nextInt();
			int best = 0;

			for ( int p : ps ) {
				if ( p < N ) {
					best = p;
				}
			}

			buffer.append( best ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private Integer[] pals() {
		List<Integer> ps = new ArrayList<Integer>();

		for ( int i = 100; i < 1000; ++i ) {
			for ( int j = 100; j < 1000; ++j ) {
				int p = i * j;

				if ( isPal( p ) ) {
					ps.add( p );
				}
			}
		}

		return ps.toArray( new Integer[ ps.size() ] );
	}

	private boolean isPal( int n ) {
		String ns = String.valueOf( n );

		int half = ns.length() / 2;
		int eidx = ns.length() - 1;

		for ( int i = 0; i < half; ++i ) {
			if ( ns.charAt( i ) != ns.charAt( eidx-- ) ) {
				return false;
			}
		}

		return true;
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
