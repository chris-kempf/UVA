package com.kempf.algo.worldcode.week27.D;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;
import java.util.StringTokenizer;

public class Solution4 {
	private StringBuilder buffer = new StringBuilder( 16384 );

	void solve() throws IOException {
		InputReader reader = new InputReader( System.in );
		int Q = reader.nextInt();

		for ( int q = 0; q < Q; ++q ) {
			int N = reader.nextInt();
			int[] ns = new int[ N ];

			for ( int n = 0; n < N; ++n ) {
				ns[n] = reader.nextInt();
			}

			Set<Integer> nims = new HashSet<Integer>();
			nims.add( ns[0] );
			nims.add( grundyNon( ns[0] ) );

			for ( int i = 1; i < N; ++i ) {
				Set<Integer> next = new HashSet<Integer>();

				int n = ns[i];
				int nsp = grundyNon( ns[i] );

				for ( int nim : nims ) {
					next.add( nim ^ n );
					next.add( nim ^ nsp );
				}

				nims = next;
			}

			boolean won = false;
			for ( int n : nims ) {
				if ( n >= N ) {
					won = true;
				}
			}

			buffer.append( won ? 'W' : 'L' ).append( '\n' );
		}

		System.out.print( buffer );
	}

	private int grundyNon( int n ) {
		if ( n == 2 ) {
			return 1;
		}

		return n + 1;
	}

	private int nimber( int[] ns ) {
		int xor = 0;

		for ( int n : ns ) {
			xor ^= n;
		}

		return xor;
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
		new Solution4().solve();
	}

}
