package com.kempf.algo.worldcode.dojo.as;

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
		int[] ns = new int[ N ];
		for ( int n = 0; n < N; ++n ) {
			ns[n] = reader.nextInt();
		}

		int[] sorted = new int[ N ];
		System.arraycopy( ns, 0, sorted, 0, N );
		Arrays.sort( sorted );

		int left = -1;
		int right = -1;
		int difs = 0;

		for ( int i = 0; i < N; ++i ) {
			if ( sorted[i] != ns[i] ) {
				++difs;

				if ( left == -1 ) {
					left = i;
				} else {
					right = i;
				}
			}
		}

		if ( difs == 0 ) {
			System.out.println( "yes" );
		} else if ( difs == 2 ) {
			int t = ns[left];
			ns[left] = ns[right];
			ns[right] = t;

			if ( sorted( ns, sorted ) ) {
				System.out.println( "yes" );
				System.out.println( "swap " + ( left + 1 ) + " " + ( right + 1 ) );
			} else {
				System.out.println( "no" );
			}
		} else {
			int i = left;
			int cut = ( right + left ) / 2;
			for ( int j = right; j > cut; --j ) {
				int t = ns[j];
				ns[j] = ns[i];
				ns[i] = t;
				++i;
			}

			if ( sorted( ns, sorted ) ) {
				System.out.println( "yes" );
				System.out.println( "reverse " + ( left + 1 ) + " " + ( right + 1 ) );
			} else {
				System.out.println( "no" );
			}
		}
	}

	private boolean sorted( int[] ns, int[] sorted ) {
		for ( int i = 0; i < ns.length; ++i ) {
			if ( ns[i] != sorted[i] ) {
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
