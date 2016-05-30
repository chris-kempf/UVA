package com.kempf.uva12705;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

class Main {
	private static int[] costs = new int[] { 0, 0, 1, 2, 3, 4, 5, 6, 5, 4, 3, 2, 1 };
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int cases = reader.nextInt();

		for ( int i = 0; i < cases; ++i ) {
			int[] used = new int[ costs.length ];
			System.arraycopy( costs, 0, used, 0, costs.length );
			List<Integer> counts = counts( reader.readln().trim() );
			int cost = 0;
			int idx = 2;

			for ( int c : counts ) {
				if ( used[idx] == 0 ) {
					++idx;
				}

				cost += c * idx;
				--used[idx];
			}

			buffer.append( cost ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private List<Integer> counts( String mess ) {
		List<Integer> counts = new ArrayList<Integer>();
		int[] alpha = new int[ 26 ];
		int[] digits = new int[ 10 ];

		for ( char c : mess.toCharArray() ) {
			if ( c >= 'A' && c <= 'Z' ) {
				++alpha[c - 'A'];
			} else if ( c >= '0' && c <= '9' ) {
				++digits[c - '0'];
			}
		}

		for ( int i = 0; i < alpha.length; ++i ) {
			if ( alpha[i] > 0 ) {
				counts.add( alpha[i] );
			}
		}

		for ( int i = 0; i < digits.length; ++i ) {
			if ( digits[i] > 0 ) {
				counts.add( digits[i] );
			}
		}

		Collections.sort( counts );
		Collections.reverse( counts );
		return counts;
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
		new Main().solve();
	}

}
