package com.kempf.algo.worldcode.week24.F;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int N = reader.nextInt();
		List<Integer> ns = new ArrayList<Integer>( N );

		for ( int n = 0; n < N; ++n ) {
			ns.add( reader.nextInt() );
		}

		if ( N == 1 ) {
			buffer.append( "-1\n" );
		} else {
			int reps = 0;

			Collections.sort( ns );
			++reps;

			int smallestDif = smallestDif( ns );
			if ( smallestDif != 0 ) {
				reps = ns.get( ns.size() - 1 ) - ns.get( 0 ) + 1;
			}

			if ( ns.size() == 1 ) {
				buffer.append( "-1\n" );
			} else {
				buffer.append( reps ).append( '\n' );
			}
		}

		System.out.print( buffer );
	}

	private int smallestDif( List<Integer> ns ) {
		int smallest = Integer.MAX_VALUE;

		for ( int i = 0, lim = ns.size() - 1; i < lim; ++i ) {
			int pos = ns.get( i + 1 ) - ns.get( i );
			if ( pos != 0 && pos < smallest ) {
				smallest = pos;
			}
		}

		return smallest == Integer.MAX_VALUE ? 0 : smallest;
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
